package com.example.ui.screens

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.BuildConfig
import com.example.R
import com.example.data.model.SocialPlatform
import com.example.ui.components.KernelCard
import com.example.ui.components.SectionHeader
import com.example.ui.components.SocialBrandIcon
import com.example.ui.components.StatusBadge
import com.example.ui.components.WhatsAppBrandIcon
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalKernelXColors

private const val WHATSAPP_PHONE_DISPLAY = "+244 927 323 898"
private const val WHATSAPP_DIRECT_URL = "https://wa.me/244927323898"
private const val DEVELOPER_EMAIL = "silviopedro922@gmail.com"

@Composable
fun CreatorDashboardScreen(
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = LocalKernelXColors.current
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current

    fun openExternalUrl(rawUrl: String) {
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(rawUrl))
            context.startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            onShowMessage("Nenhuma aplicação encontrada para abrir o link.")
        } catch (_: Exception) {
            onShowMessage("Não foi possível abrir o link: $rawUrl")
        }
    }

    fun sendEmailToDeveloper() {
        val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:$DEVELOPER_EMAIL")
            putExtra(Intent.EXTRA_EMAIL, arrayOf(DEVELOPER_EMAIL))
            putExtra(Intent.EXTRA_SUBJECT, "Contacto — KERNEL X (${BuildConfig.VERSION_NAME})")
        }
        try {
            context.startActivity(emailIntent)
        } catch (_: ActivityNotFoundException) {
            onShowMessage("Nenhuma aplicação de e-mail instalada. Endereço copiado.")
            clipboard.setText(AnnotatedString(DEVELOPER_EMAIL))
        } catch (_: Exception) {
            onShowMessage("Não foi possível abrir a aplicação de e-mail.")
        }
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 920.dp)
                .fillMaxSize()
                .testTag("creator_lazy_list"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // 1. Developer Hero Card
            item {
                val shape = RoundedCornerShape(22.dp)
                val borderBrush = remember(ext.cyanAccent, ext.electricBlue) {
                    Brush.linearGradient(
                        listOf(
                            ext.cyanAccent.copy(alpha = 0.72f),
                            ext.electricBlue.copy(alpha = 0.65f),
                            ext.cyanAccent.copy(alpha = 0.45f)
                        )
                    )
                }
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(shape),
                    shape = shape,
                    color = ext.cardBackground,
                    border = BorderStroke(1.2.dp, borderBrush)
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_creator_banner),
                            contentDescription = "Fundo futurista do painel do criador",
                            contentScale = ContentScale.Crop,
                            alpha = if (ext.isDark) 0.40f else 0.14f,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(240.dp)
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(240.dp)
                                .background(
                                    Brush.verticalGradient(
                                        listOf(
                                            Color.Transparent,
                                            ext.cardBackground.copy(alpha = 0.86f),
                                            ext.cardBackground
                                        )
                                    )
                                )
                        )

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Top
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.img_kernelx_logo),
                                    contentDescription = "Logótipo KERNEL X",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(72.dp)
                                        .clip(RoundedCornerShape(18.dp))
                                        .border(
                                            1.5.dp,
                                            ext.cyanAccent.copy(alpha = 0.75f),
                                            RoundedCornerShape(18.dp)
                                        )
                                )

                                Column(horizontalAlignment = Alignment.End) {
                                    StatusBadge(
                                        text = "CREATOR DASHBOARD",
                                        color = ext.cyanAccent,
                                        showDot = true
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    StatusBadge(
                                        text = "v${BuildConfig.VERSION_NAME}",
                                        color = ext.electricBlue
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "Sílvio Pedro",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Icon(
                                    imageVector = Icons.Rounded.Verified,
                                    contentDescription = "Desenvolvedor verificado",
                                    tint = ext.cyanAccent,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Desenvolvedor e criador do KERNEL X.",
                                style = MaterialTheme.typography.titleSmall,
                                color = ext.cyanAccent
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "KERNEL X — Android System Monitor",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Desenvolvedor de soluções tecnológicas, aplicações e ferramentas Android.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // 2. WhatsApp Direct Contact Card
            item {
                KernelCard(
                    borderColor = ext.cyberGreen.copy(alpha = 0.55f),
                    containerColor = ext.cardBackground
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(46.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(ext.cyberGreen.copy(alpha = 0.14f)),
                                contentAlignment = Alignment.Center
                            ) {
                                WhatsAppBrandIcon(size = 28.dp, tint = ext.cyberGreen)
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "CONTACTO DIRETO • WHATSAPP",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = ext.cyberGreen
                                )
                                Text(
                                    text = WHATSAPP_PHONE_DISPLAY,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        IconButton(
                            onClick = {
                                clipboard.setText(AnnotatedString(WHATSAPP_PHONE_DISPLAY))
                                onShowMessage("Número $WHATSAPP_PHONE_DISPLAY copiado.")
                            },
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("btn_copy_whatsapp")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.ContentCopy,
                                contentDescription = "Copiar número do WhatsApp",
                                tint = ext.cyanAccent
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = { openExternalUrl(WHATSAPP_DIRECT_URL) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("btn_contact_whatsapp"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ext.cyberGreen,
                            contentColor = Color(0xFF04070E)
                        )
                    ) {
                        WhatsAppBrandIcon(size = 20.dp, tint = Color(0xFF04070E))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "CONTACTAR NO WHATSAPP",
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            // 3. E-mail Contact Card
            item {
                KernelCard(
                    borderColor = ext.electricBlue.copy(alpha = 0.55f),
                    containerColor = ext.cardBackground
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(46.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(ext.electricBlue.copy(alpha = 0.16f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Email,
                                    contentDescription = "E-mail do desenvolvedor",
                                    tint = ext.cyanAccent,
                                    modifier = Modifier.size(26.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "CORREIO ELETRÓNICO",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = ext.cyanAccent
                                )
                                Text(
                                    text = DEVELOPER_EMAIL,
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    color = MaterialTheme.colorScheme.onSurface,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        IconButton(
                            onClick = {
                                clipboard.setText(AnnotatedString(DEVELOPER_EMAIL))
                                onShowMessage("E-mail $DEVELOPER_EMAIL copiado.")
                            },
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("btn_copy_email")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.ContentCopy,
                                contentDescription = "Copiar e-mail",
                                tint = ext.cyanAccent
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = ::sendEmailToDeveloper,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("btn_send_email"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ext.electricBlue,
                            contentColor = Color.White
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Email,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "ENVIAR E-MAIL",
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            // 4. Official Social Networks Header
            item {
                SectionHeader(
                    title = "Redes Sociais Oficiais",
                    icon = Icons.Rounded.Code
                )
            }

            // 5. Fixed Official Social Network Cards (Facebook, Instagram, YouTube, GitHub)
            val rows = SocialPlatform.entries.chunked(2)
            items(rows.size) { rowIdx ->
                val pair = rows[rowIdx]
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    pair.forEach { platform ->
                        FixedSocialNetworkCard(
                            platform = platform,
                            onClick = { openExternalUrl(platform.officialUrl) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (pair.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }

            // 6. Acknowledgements & Copyright Footer
            item {
                KernelCard(borderColor = ext.electricBlue.copy(alpha = 0.45f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.Favorite,
                            contentDescription = "Agradecimentos aos utilizadores",
                            tint = ext.cyanAccent,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "AGRADECIMENTOS AOS UTILIZADORES",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = ext.cyanAccent
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Obrigado por utilizares o KERNEL X. Este projeto foi desenvolvido com dedicação e paixão pela tecnologia. O teu apoio é importante para continuar a melhorar esta aplicação.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(ext.cardElevated)
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "© 2026 Sílvio Pedro. Todos os direitos reservados.",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "KERNEL X • Versão ${BuildConfig.VERSION_NAME}",
                            style = MaterialTheme.typography.labelSmall,
                            color = ext.cyanAccent
                        )
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun FixedSocialNetworkCard(
    platform: SocialPlatform,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = LocalKernelXColors.current
    val brandAccent = when (platform) {
        SocialPlatform.FACEBOOK -> Color(0xFF1877F2)
        SocialPlatform.INSTAGRAM -> Color(0xFFE4405F)
        SocialPlatform.YOUTUBE -> Color(0xFFFF0033)
        SocialPlatform.GITHUB -> ext.electricBlue
    }

    KernelCard(
        onClick = onClick,
        borderColor = brandAccent.copy(alpha = 0.55f),
        modifier = modifier.testTag("social_card_${platform.name.lowercase()}")
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(brandAccent.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center
            ) {
                SocialBrandIcon(
                    platform = platform,
                    size = 22.dp,
                    tint = brandAccent
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                contentDescription = "Abrir ${platform.displayName}",
                tint = ext.cyanAccent,
                modifier = Modifier.size(16.dp)
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = platform.displayName,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = platform.officialUrl,
            style = MaterialTheme.typography.labelSmall,
            color = ext.cyanAccent,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}
