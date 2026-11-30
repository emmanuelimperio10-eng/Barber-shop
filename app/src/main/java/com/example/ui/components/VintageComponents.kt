package com.example.ui.components

import android.graphics.Bitmap
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCut
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.data.BarberCatalog
import com.example.data.GalleryPhoto
import com.example.data.ShopConfig
import com.example.ui.BarberTab
import com.example.ui.theme.AgedBronze
import com.example.ui.theme.AgedParchment
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.BarberNavy
import com.example.ui.theme.BarberRed
import com.example.ui.theme.CoffeeBrown
import com.example.ui.theme.CreamPaper
import com.example.ui.theme.EspressoDark
import com.example.ui.theme.InkDark
import com.example.ui.theme.InkMutedOnDark
import com.example.ui.theme.InkOnDark
import com.example.ui.theme.MatteBlack
import com.example.ui.theme.WarmSand
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.qrcode.QRCodeWriter

@Composable
fun BarberPoleAccentStrip(
  modifier: Modifier = Modifier,
  height: Dp = 6.dp,
) {
  Canvas(
    modifier = modifier
      .fillMaxWidth()
      .height(height)
  ) {
    val stripeWidth = 18.dp.toPx()
    val colors = listOf(BarberRed, CreamPaper, BarberNavy, AgedBronze)
    var x = -size.height
    var idx = 0
    while (x < size.width + size.height) {
      val path = Path().apply {
        moveTo(x, size.height)
        lineTo(x + stripeWidth, size.height)
        lineTo(x + stripeWidth + size.height, 0f)
        lineTo(x + size.height, 0f)
        close()
      }
      drawPath(path = path, color = colors[idx % colors.size])
      x += stripeWidth
      idx++
    }
  }
}

@Composable
fun VintageOrnamentDivider(
  modifier: Modifier = Modifier,
  color: Color = AgedBronze,
) {
  Row(
    modifier = modifier.fillMaxWidth(),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.Center,
  ) {
    Box(
      modifier = Modifier
        .weight(1f)
        .height(1.dp)
        .background(
          Brush.horizontalGradient(
            colors = listOf(Color.Transparent, color.copy(alpha = 0.85f))
          )
        )
    )
    Canvas(
      modifier = Modifier
        .padding(horizontal = 12.dp)
        .size(14.dp)
    ) {
      val cx = size.width / 2f
      val cy = size.height / 2f
      val path = Path().apply {
        moveTo(cx, 0f)
        lineTo(size.width, cy)
        lineTo(cx, size.height)
        lineTo(0f, cy)
        close()
      }
      drawPath(path = path, color = color)
    }
    Box(
      modifier = Modifier
        .weight(1f)
        .height(1.dp)
        .background(
          Brush.horizontalGradient(
            colors = listOf(color.copy(alpha = 0.85f), Color.Transparent)
          )
        )
    )
  }
}

@Composable
fun VintagePosterFrame(
  modifier: Modifier = Modifier,
  containerColor: Color = MaterialTheme.colorScheme.surface,
  borderColor: Color = AgedBronze,
  content: @Composable ColumnScope.() -> Unit,
) {
  Surface(
    modifier = modifier
      .fillMaxWidth()
      .border(1.5.dp, borderColor, MaterialTheme.shapes.medium),
    shape = MaterialTheme.shapes.medium,
    color = containerColor,
    tonalElevation = 2.dp,
    shadowElevation = 3.dp,
  ) {
    Box(
      modifier = Modifier
        .padding(5.dp)
        .border(0.75.dp, borderColor.copy(alpha = 0.55f), MaterialTheme.shapes.small)
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(16.dp),
        content = content,
      )
    }
  }
}

@Composable
fun VintageSealBadge(
  text: String,
  modifier: Modifier = Modifier,
  containerColor: Color = EspressoDark,
  contentColor: Color = AntiqueGold,
) {
  Surface(
    modifier = modifier.border(1.dp, AgedBronze, RoundedCornerShape(4.dp)),
    color = containerColor,
    shape = RoundedCornerShape(4.dp),
  ) {
    Text(
      text = text.uppercase(),
      style = MaterialTheme.typography.labelSmall,
      color = contentColor,
      modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
      textAlign = TextAlign.Center,
    )
  }
}

@Composable
fun SectionHeader(
  eyebrow: String,
  title: String,
  subtitle: String? = null,
  modifier: Modifier = Modifier,
) {
  Column(
    modifier = modifier.fillMaxWidth(),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    Text(
      text = eyebrow.uppercase(),
      style = MaterialTheme.typography.labelSmall,
      color = MaterialTheme.colorScheme.tertiary,
      textAlign = TextAlign.Center,
    )
    Spacer(modifier = Modifier.height(4.dp))
    Text(
      text = title.uppercase(),
      style = MaterialTheme.typography.displaySmall,
      color = MaterialTheme.colorScheme.onBackground,
      textAlign = TextAlign.Center,
    )
    if (subtitle != null) {
      Spacer(modifier = Modifier.height(6.dp))
      Text(
        text = subtitle,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center,
      )
    }
    Spacer(modifier = Modifier.height(10.dp))
    VintageOrnamentDivider()
  }
}

@Composable
fun QrCodeCard(
  url: String,
  modifier: Modifier = Modifier,
) {
  val qrBitmap = remember(url) { generateQrBitmap(url.ifBlank { "https://google.com" }, 440) }
  Surface(
    modifier = modifier
      .border(1.5.dp, AgedBronze, RoundedCornerShape(10.dp)),
    shape = RoundedCornerShape(10.dp),
    color = Color.White,
    shadowElevation = 4.dp,
  ) {
    Column(
      modifier = Modifier.padding(14.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      if (qrBitmap != null) {
        Image(
          bitmap = qrBitmap.asImageBitmap(),
          contentDescription = "QR Code para avaliar a Barber Shop Central no Google",
          modifier = Modifier.size(176.dp),
          contentScale = ContentScale.Fit,
        )
      } else {
        Box(
          modifier = Modifier.size(176.dp),
          contentAlignment = Alignment.Center,
        ) {
          Text(
            text = "QR Indisponível",
            style = MaterialTheme.typography.bodySmall,
            color = InkDark,
          )
        }
      }
      Spacer(modifier = Modifier.height(6.dp))
      Text(
        text = "APONTE A CÂMERA PARA AVALIAR",
        style = MaterialTheme.typography.labelSmall,
        color = CoffeeBrown,
        textAlign = TextAlign.Center,
      )
    }
  }
}

private fun generateQrBitmap(content: String, sizePx: Int): Bitmap? {
  return try {
    val hints = mapOf(
      EncodeHintType.MARGIN to 1,
      EncodeHintType.CHARACTER_SET to "UTF-8",
    )
    val matrix = QRCodeWriter().encode(content, BarcodeFormat.QR_CODE, sizePx, sizePx, hints)
    val bitmap = Bitmap.createBitmap(sizePx, sizePx, Bitmap.Config.ARGB_8888)
    val darkColor = android.graphics.Color.rgb(26, 20, 16)
    val lightColor = android.graphics.Color.WHITE
    for (x in 0 until sizePx) {
      for (y in 0 until sizePx) {
        bitmap.setPixel(x, y, if (matrix.get(x, y)) darkColor else lightColor)
      }
    }
    bitmap
  } catch (_: Exception) {
    null
  }
}

@Composable
fun PhotoLightboxDialog(
  photo: GalleryPhoto,
  onDismiss: () -> Unit,
) {
  val allPhotos = BarberCatalog.galleryPhotos
  val initialIdx = remember(photo) {
    allPhotos.indexOfFirst { it.id == photo.id }.coerceAtLeast(0)
  }
  var currentIndex by remember(photo) { mutableIntStateOf(initialIdx) }
  val activePhoto = allPhotos.getOrElse(currentIndex) { photo }

  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false),
  ) {
    BackHandler(onBack = onDismiss)
    Box(
      modifier = Modifier
        .fillMaxSize()
        .background(MatteBlack.copy(alpha = 0.96f))
        .clickable(onClick = onDismiss)
        .padding(16.dp),
      contentAlignment = Alignment.Center,
    ) {
      Column(
        modifier = Modifier
          .widthIn(max = 660.dp)
          .fillMaxWidth()
          .clickable(enabled = false) {},
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            VintageSealBadge(text = activePhoto.category.label)
            Text(
              text = "${currentIndex + 1} / ${allPhotos.size}",
              style = MaterialTheme.typography.labelMedium,
              color = AntiqueGold,
            )
          }
          IconButton(
            onClick = onDismiss,
            modifier = Modifier
              .minimumInteractiveComponentSize()
              .testTag("close_lightbox_button"),
          ) {
            Icon(
              imageVector = Icons.Default.Close,
              contentDescription = "Fechar foto",
              tint = InkOnDark,
            )
          }
        }
        Spacer(modifier = Modifier.height(10.dp))
        Surface(
          modifier = Modifier
            .fillMaxWidth()
            .border(2.dp, AgedBronze, RoundedCornerShape(8.dp)),
          shape = RoundedCornerShape(8.dp),
          color = EspressoDark,
        ) {
          Image(
            painter = painterResource(id = activePhoto.imageRes),
            contentDescription = activePhoto.title,
            modifier = Modifier
              .fillMaxWidth()
              .height(480.dp),
            contentScale = ContentScale.Fit,
          )
        }
        Spacer(modifier = Modifier.height(14.dp))
        Text(
          text = activePhoto.title,
          style = MaterialTheme.typography.headlineMedium,
          color = AntiqueGold,
          textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
          text = activePhoto.caption,
          style = MaterialTheme.typography.bodyMedium,
          color = InkMutedOnDark,
          textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(14.dp))
        Row(
          horizontalArrangement = Arrangement.spacedBy(20.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          IconButton(
            onClick = {
              currentIndex = if (currentIndex == 0) allPhotos.lastIndex else currentIndex - 1
            },
            modifier = Modifier
              .size(48.dp)
              .background(EspressoDark, CircleShape)
              .border(1.dp, AgedBronze, CircleShape)
              .testTag("lightbox_prev_button"),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.ArrowBack,
              contentDescription = "Foto anterior",
              tint = AntiqueGold,
            )
          }
          IconButton(
            onClick = {
              currentIndex = (currentIndex + 1) % allPhotos.size
            },
            modifier = Modifier
              .size(48.dp)
              .background(EspressoDark, CircleShape)
              .border(1.dp, AgedBronze, CircleShape)
              .testTag("lightbox_next_button"),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.ArrowForward,
              contentDescription = "Próxima foto",
              tint = AntiqueGold,
            )
          }
        }
      }
    }
  }
}

@Composable
fun VintageFooter(
  config: ShopConfig,
  onNavigateTab: (BarberTab) -> Unit,
  onOpenWhatsApp: () -> Unit,
  onOpenInstagram: () -> Unit,
  onOpenMaps: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier = modifier.fillMaxWidth(),
    color = EspressoDark,
  ) {
    Column(
      modifier = Modifier.fillMaxWidth(),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      BarberPoleAccentStrip(height = 5.dp)
      Column(
        modifier = Modifier
          .widthIn(max = 720.dp)
          .fillMaxWidth()
          .padding(horizontal = 20.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        Image(
          painter = painterResource(id = R.drawable.photo_logo_crest),
          contentDescription = "Logo Barber Shop Central",
          modifier = Modifier
            .size(74.dp)
            .clip(CircleShape)
            .border(2.dp, AgedBronze, CircleShape),
          contentScale = ContentScale.Crop,
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
          text = "BARBER SHOP CENTRAL",
          style = MaterialTheme.typography.headlineSmall,
          color = AntiqueGold,
          textAlign = TextAlign.Center,
        )
        Text(
          text = "Williton • Cabo de Santo Agostinho, PE",
          style = MaterialTheme.typography.bodySmall,
          color = InkMutedOnDark,
          textAlign = TextAlign.Center,
        )

        Spacer(modifier = Modifier.height(16.dp))
        VintageOrnamentDivider(color = AgedBronze.copy(alpha = 0.65f))
        Spacer(modifier = Modifier.height(16.dp))

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(
                imageVector = Icons.Default.LocationOn,
                contentDescription = null,
                tint = AgedBronze,
                modifier = Modifier.size(16.dp),
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "ENDEREÇO",
                style = MaterialTheme.typography.labelSmall,
                color = AntiqueGold,
              )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
              text = config.address,
              style = MaterialTheme.typography.bodySmall,
              color = InkOnDark,
            )
          }
          Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(
                imageVector = Icons.Default.AccessTime,
                contentDescription = null,
                tint = AgedBronze,
                modifier = Modifier.size(16.dp),
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "HORÁRIOS",
                style = MaterialTheme.typography.labelSmall,
                color = AntiqueGold,
              )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
              text = config.weekdayHours,
              style = MaterialTheme.typography.bodySmall,
              color = InkOnDark,
            )
            Text(
              text = config.durationNote,
              style = MaterialTheme.typography.bodySmall,
              color = InkMutedOnDark,
            )
          }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          FooterActionButton(
            label = "WhatsApp",
            icon = Icons.Default.Phone,
            onClick = onOpenWhatsApp,
            testTag = "footer_whatsapp_button",
            modifier = Modifier.weight(1f),
          )
          FooterActionButton(
            label = "Instagram",
            icon = Icons.Default.PhotoCamera,
            onClick = onOpenInstagram,
            testTag = "footer_instagram_button",
            modifier = Modifier.weight(1f),
          )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          FooterActionButton(
            label = "Google Maps",
            icon = Icons.Default.Map,
            onClick = onOpenMaps,
            testTag = "footer_maps_button",
            modifier = Modifier.weight(1f),
          )
          FooterActionButton(
            label = "Serviços",
            icon = Icons.Default.ContentCut,
            onClick = { onNavigateTab(BarberTab.SERVICES) },
            testTag = "footer_services_button",
            modifier = Modifier.weight(1f),
          )
        }

        Spacer(modifier = Modifier.height(18.dp))
        Text(
          text = "“Seu estilo. Sua identidade. Nossa tradição.”",
          style = MaterialTheme.typography.titleMedium.copy(fontStyle = FontStyle.Italic),
          color = AntiqueGold,
          textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
          text = config.instagramHandle,
          style = MaterialTheme.typography.labelSmall,
          color = InkMutedOnDark,
          textAlign = TextAlign.Center,
        )
      }
    }
  }
}

@Composable
private fun FooterActionButton(
  label: String,
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  onClick: () -> Unit,
  testTag: String,
  modifier: Modifier = Modifier,
) {
  OutlinedButton(
    onClick = onClick,
    modifier = modifier
      .minimumInteractiveComponentSize()
      .testTag(testTag),
    border = BorderStroke(1.dp, AgedBronze.copy(alpha = 0.7f)),
    colors = ButtonDefaults.outlinedButtonColors(contentColor = InkOnDark),
    shape = RoundedCornerShape(6.dp),
  ) {
    Icon(
      imageVector = icon,
      contentDescription = null,
      tint = AntiqueGold,
      modifier = Modifier.size(16.dp),
    )
    Spacer(modifier = Modifier.width(6.dp))
    Text(
      text = label,
      style = MaterialTheme.typography.labelMedium,
      maxLines = 1,
    )
  }
}
