package com.example.data.collector

import android.opengl.EGL14
import android.opengl.EGLConfig
import android.opengl.EGLContext
import android.opengl.EGLDisplay
import android.opengl.EGLSurface
import android.opengl.GLES20
import android.os.SystemClock
import kotlinx.coroutines.CancellationException
import com.example.data.model.GpuInfo

object GpuInfoCollector {
    @Volatile
    private var cachedGpuInfo: GpuInfo? = null

    private var lastAttemptAtMs: Long? = null

    @Synchronized
    fun getGpuInfo(): GpuInfo {
        cachedGpuInfo?.let { return it }
        val now = SystemClock.elapsedRealtime()
        if (cacheIsCurrent(lastAttemptAtMs, now, 60_000L, false)) return GpuInfo()
        lastAttemptAtMs = now
        val result = queryEglGpuInfo()
        if (result.available) cachedGpuInfo = result
        return result
    }

    private fun queryEglGpuInfo(): GpuInfo {
        var display: EGLDisplay? = null
        var context: EGLContext? = null
        var surface: EGLSurface? = null
        var initialized = false
        var madeCurrent = false
        return try {
            // Do not replace or release a context that belongs to the caller.
            val existing = EGL14.eglGetCurrentContext()
            if (existing != null && existing != EGL14.EGL_NO_CONTEXT) return readCurrentRenderer()
            display = EGL14.eglGetDisplay(EGL14.EGL_DEFAULT_DISPLAY)
            if (display == null || display == EGL14.EGL_NO_DISPLAY) {
                return GpuInfo(available = false)
            }
            val version = IntArray(2)
            if (!EGL14.eglInitialize(display, version, 0, version, 1)) {
                return GpuInfo(available = false)
            }
            initialized = true

            val configAttribs = intArrayOf(
                EGL14.EGL_RENDERABLE_TYPE, EGL14.EGL_OPENGL_ES2_BIT,
                EGL14.EGL_SURFACE_TYPE, EGL14.EGL_PBUFFER_BIT,
                EGL14.EGL_RED_SIZE, 8,
                EGL14.EGL_GREEN_SIZE, 8,
                EGL14.EGL_BLUE_SIZE, 8,
                EGL14.EGL_NONE
            )
            val configs = arrayOfNulls<EGLConfig>(1)
            val numConfigs = IntArray(1)
            if (!EGL14.eglChooseConfig(display, configAttribs, 0, configs, 0, 1, numConfigs, 0) ||
                numConfigs[0] <= 0 || configs[0] == null
            ) {
                return GpuInfo(available = false)
            }

            val contextAttribs = intArrayOf(
                EGL14.EGL_CONTEXT_CLIENT_VERSION, 2,
                EGL14.EGL_NONE
            )
            context = EGL14.eglCreateContext(display, configs[0], EGL14.EGL_NO_CONTEXT, contextAttribs, 0)
            if (context == null || context == EGL14.EGL_NO_CONTEXT) {
                return GpuInfo(available = false)
            }

            val surfaceAttribs = intArrayOf(
                EGL14.EGL_WIDTH, 1,
                EGL14.EGL_HEIGHT, 1,
                EGL14.EGL_NONE
            )
            surface = EGL14.eglCreatePbufferSurface(display, configs[0], surfaceAttribs, 0)
            if (surface == null || surface == EGL14.EGL_NO_SURFACE) {
                return GpuInfo(available = false)
            }

            if (!EGL14.eglMakeCurrent(display, surface, surface, context)) {
                return GpuInfo(available = false)
            }

            madeCurrent = true
            readCurrentRenderer()
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (_: Exception) {
            GpuInfo(available = false)
        } finally {
            try {
                if (initialized && display != null && display != EGL14.EGL_NO_DISPLAY) {
                    if (madeCurrent) EGL14.eglMakeCurrent(
                        display,
                        EGL14.EGL_NO_SURFACE,
                        EGL14.EGL_NO_SURFACE,
                        EGL14.EGL_NO_CONTEXT
                    )
                    if (surface != null && surface != EGL14.EGL_NO_SURFACE) {
                        EGL14.eglDestroySurface(display, surface)
                    }
                    if (context != null && context != EGL14.EGL_NO_CONTEXT) {
                        EGL14.eglDestroyContext(display, context)
                    }
                    EGL14.eglTerminate(display)
                }
            } catch (_: Throwable) {
            }
        }
    }

    private fun readCurrentRenderer(): GpuInfo {
        val vendor = GLES20.glGetString(GLES20.GL_VENDOR)?.takeIf { it.isNotBlank() }
        val renderer = GLES20.glGetString(GLES20.GL_RENDERER)?.takeIf { it.isNotBlank() }
        val glVersion = GLES20.glGetString(GLES20.GL_VERSION)?.takeIf { it.isNotBlank() }

        val evidence = rendererEvidence(renderer, contextCurrent = true)
        return GpuInfo(
            vendor = vendor,
            renderer = renderer,
            version = glVersion,
            available = evidence != RendererEvidence.UNAVAILABLE,
            rendererEvidenceLabel = when (evidence) {
                RendererEvidence.UNAVAILABLE -> "Não disponível"
                RendererEvidence.SOFTWARE_INDICATED -> "Renderizador indica software"
                RendererEvidence.REPORTED_RENDERER -> "Renderizador reportado pelo contexto EGL"
            }
        )
    }
}
