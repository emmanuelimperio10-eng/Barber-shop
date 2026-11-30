package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.ContentCut
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.BarberCatalog
import com.example.data.GalleryPhoto
import com.example.data.ShopConfig
import com.example.ui.BarberTab
import com.example.ui.components.BarberPoleAccentStrip
import com.example.ui.components.SectionHeader
import com.example.ui.components.VintageFooter
import com.example.ui.components.VintageOrnamentDivider
import com.example.ui.components.VintagePosterFrame
import com.example.ui.components.VintageSealBadge
import com.example.ui.theme.AgedBronze
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.CoffeeBrown
import com.example.ui.theme.CreamPaper
import com.example.ui.theme.DarkOlive
import com.example.ui.theme.EspressoDark
import com.example.ui.theme.InkMutedOnDark
import com.example.ui.theme.InkOnDark

@Composable
fun HomeScreen(
  config: ShopConfig,
  onNavigateTab: (BarberTab) -> Unit,
  onOpenPhoto: (GalleryPhoto) -> Unit,
  onOpenWhatsApp: () -> Unit,
  onOpenInstagram: () -> Unit,
  onOpenMaps: () -> Unit,
  modifier: Modifier = Modifier,
) {
  LazyColumn(
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background),
    contentPadding = PaddingValues(bottom = 0.dp),
  ) {
    // 1. HERO POSTER SECTION WITH HIGH-VISIBILITY REAL PHOTO
    item {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .background(EspressoDark),
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        BarberPoleAccentStrip(height = 6.dp)

        Box(
          modifier = Modifier
            .widthIn(max = 800.dp)
            .fillMaxWidth()
        ) {
          Column(modifier = Modifier.fillMaxWidth()) {
            // Crisp, bright, large hero photo with interactive switcher and zero obstructing overlays
            val heroPhotoIds = remember {
              listOf("barber_tools", "williton_portrait", "fade_after", "kids_cut")
            }
            var selectedHeroIdx by remember { mutableIntStateOf(0) }
            val activeHeroPhoto = remember(selectedHeroIdx) {
              val targetId = heroPhotoIds[selectedHeroIdx]
              BarberCatalog.galleryPhotos.first { it.id == targetId }
            }

            Box(
              modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(top = 14.dp, bottom = 10.dp)
                .border(2.dp, AgedBronze, RoundedCornerShape(10.dp))
                .clip(RoundedCornerShape(10.dp))
                .clickable { onOpenPhoto(activeHeroPhoto) }
                .testTag("hero_photo_card")
            ) {
              Image(
                painter = painterResource(id = activeHeroPhoto.imageRes),
                contentDescription = activeHeroPhoto.title,
                modifier = Modifier
                  .fillMaxWidth()
                  .height(350.dp),
                contentScale = ContentScale.Crop,
                alignment = Alignment.TopCenter,
              )
            }

            // Thumbnail selector + unobstructed caption bar below hero photo
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(bottom = 12.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                heroPhotoIds.forEachIndexed { idx, id ->
                  val thumbPhoto = BarberCatalog.galleryPhotos.first { it.id == id }
                  val isSelected = idx == selectedHeroIdx
                  Box(
                    modifier = Modifier
                      .size(if (isSelected) 54.dp else 48.dp)
                      .clip(RoundedCornerShape(8.dp))
                      .border(
                        width = if (isSelected) 2.5.dp else 1.dp,
                        color = if (isSelected) AntiqueGold else AgedBronze.copy(alpha = 0.6f),
                        shape = RoundedCornerShape(8.dp),
                      )
                      .clickable { selectedHeroIdx = idx }
                      .testTag("hero_thumb_$id")
                  ) {
                    Image(
                      painter = painterResource(id = thumbPhoto.imageRes),
                      contentDescription = thumbPhoto.title,
                      contentScale = ContentScale.Crop,
                      alignment = Alignment.TopCenter,
                      modifier = Modifier.fillMaxSize(),
                    )
                  }
                }
              }

              TextButton(
                onClick = { onOpenPhoto(activeHeroPhoto) },
                modifier = Modifier.minimumInteractiveComponentSize(),
              ) {
                Icon(
                  imageVector = Icons.Default.ZoomIn,
                  contentDescription = "Ampliar foto",
                  tint = AntiqueGold,
                  modifier = Modifier.size(16.dp),
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = "Ampliar",
                  style = MaterialTheme.typography.labelSmall,
                  color = InkOnDark,
                )
              }
            }

            // Classic Vintage Poster Plaque below photo
            Column(
              modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(bottom = 26.dp),
              horizontalAlignment = Alignment.CenterHorizontally,
            ) {
              Image(
                painter = painterResource(id = R.drawable.photo_logo_crest),
                contentDescription = "Brasão Barber Shop Central",
                modifier = Modifier
                  .size(86.dp)
                  .clip(CircleShape)
                  .border(2.5.dp, AntiqueGold, CircleShape),
                contentScale = ContentScale.Crop,
              )

              Spacer(modifier = Modifier.height(6.dp))
              VintageSealBadge(text = "CABO DE SANTO AGOSTINHO • PE")
              Spacer(modifier = Modifier.height(12.dp))

              Text(
                text = "BARBER SHOP CENTRAL",
                style = MaterialTheme.typography.displayLarge,
                color = AntiqueGold,
                textAlign = TextAlign.Center,
              )
              Spacer(modifier = Modifier.height(6.dp))
              Text(
                text = "TRADIÇÃO, ESTILO E PERSONALIDADE.",
                style = MaterialTheme.typography.titleSmall,
                color = InkOnDark,
                textAlign = TextAlign.Center,
              )
              Spacer(modifier = Modifier.height(10.dp))
              VintageOrnamentDivider(color = AgedBronze)
              Spacer(modifier = Modifier.height(12.dp))

              Text(
                text = "“Mais que um corte, uma experiência. Estilo clássico, atendimento de qualidade e personalidade em cada detalhe.”",
                style = MaterialTheme.typography.bodyLarge.copy(fontStyle = FontStyle.Italic),
                color = InkMutedOnDark,
                textAlign = TextAlign.Center,
              )

              Spacer(modifier = Modifier.height(20.dp))

              BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                val isWide = maxWidth >= 420.dp
                if (isWide) {
                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                  ) {
                    Button(
                      onClick = { onNavigateTab(BarberTab.BOOKING) },
                      modifier = Modifier
                        .weight(1f)
                        .minimumInteractiveComponentSize()
                        .testTag("hero_book_button"),
                      colors = ButtonDefaults.buttonColors(
                        containerColor = AntiqueGold,
                        contentColor = EspressoDark,
                      ),
                      shape = RoundedCornerShape(6.dp),
                    ) {
                      Icon(
                        imageVector = Icons.Default.CalendarMonth,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                      )
                      Spacer(modifier = Modifier.width(8.dp))
                      Text(
                        text = "AGENDAR HORÁRIO",
                        style = MaterialTheme.typography.labelLarge,
                      )
                    }

                    OutlinedButton(
                      onClick = { onNavigateTab(BarberTab.SERVICES) },
                      modifier = Modifier
                        .weight(1f)
                        .minimumInteractiveComponentSize()
                        .testTag("hero_services_button"),
                      border = BorderStroke(1.5.dp, AgedBronze),
                      colors = ButtonDefaults.outlinedButtonColors(contentColor = InkOnDark),
                      shape = RoundedCornerShape(6.dp),
                    ) {
                      Icon(
                        imageVector = Icons.Default.ContentCut,
                        contentDescription = null,
                        tint = AntiqueGold,
                        modifier = Modifier.size(18.dp),
                      )
                      Spacer(modifier = Modifier.width(8.dp))
                      Text(
                        text = "CONHECER SERVIÇOS",
                        style = MaterialTheme.typography.labelLarge,
                      )
                    }
                  }
                } else {
                  Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                  ) {
                    Button(
                      onClick = { onNavigateTab(BarberTab.BOOKING) },
                      modifier = Modifier
                        .fillMaxWidth()
                        .minimumInteractiveComponentSize()
                        .testTag("hero_book_button"),
                      colors = ButtonDefaults.buttonColors(
                        containerColor = AntiqueGold,
                        contentColor = EspressoDark,
                      ),
                      shape = RoundedCornerShape(6.dp),
                    ) {
                      Icon(
                        imageVector = Icons.Default.CalendarMonth,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                      )
                      Spacer(modifier = Modifier.width(8.dp))
                      Text(
                        text = "AGENDAR HORÁRIO",
                        style = MaterialTheme.typography.labelLarge,
                      )
                    }

                    OutlinedButton(
                      onClick = { onNavigateTab(BarberTab.SERVICES) },
                      modifier = Modifier
                        .fillMaxWidth()
                        .minimumInteractiveComponentSize()
                        .testTag("hero_services_button"),
                      border = BorderStroke(1.5.dp, AgedBronze),
                      colors = ButtonDefaults.outlinedButtonColors(contentColor = InkOnDark),
                      shape = RoundedCornerShape(6.dp),
                    ) {
                      Icon(
                        imageVector = Icons.Default.ContentCut,
                        contentDescription = null,
                        tint = AntiqueGold,
                        modifier = Modifier.size(18.dp),
                      )
                      Spacer(modifier = Modifier.width(8.dp))
                      Text(
                        text = "CONHECER SERVIÇOS",
                        style = MaterialTheme.typography.labelLarge,
                      )
                    }
                  }
                }
              }
            }
          }
        }
        BarberPoleAccentStrip(height = 4.dp)
      }
    }

    // 2. SOBRE A BARBEARIA & WILLITON (HIGH-VISIBILITY PORTRAIT)
    item {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp, vertical = 22.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        Box(modifier = Modifier.widthIn(max = 720.dp).fillMaxWidth()) {
          Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            SectionHeader(
              eyebrow = "A Casa & O Barbeiro",
              title = "Sobre a Barbearia",
              subtitle = "Administrada por Williton Martins no Cabo de Santo Agostinho, PE",
            )

            VintagePosterFrame {
              BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                val wide = maxWidth >= 520.dp
                if (wide) {
                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                  ) {
                    WillitonPhotoFrame(
                      onClick = {
                        onOpenPhoto(
                          BarberCatalog.galleryPhotos.first { it.id == "williton_portrait" }
                        )
                      },
                      modifier = Modifier
                        .width(245.dp)
                        .height(310.dp),
                    )
                    AboutTextBlock(
                      onOpenGallery = { onNavigateTab(BarberTab.GALLERY) },
                      modifier = Modifier.weight(1f),
                    )
                  }
                } else {
                  Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                  ) {
                    WillitonPhotoFrame(
                      onClick = {
                        onOpenPhoto(
                          BarberCatalog.galleryPhotos.first { it.id == "williton_portrait" }
                        )
                      },
                      modifier = Modifier
                        .fillMaxWidth()
                        .height(350.dp),
                    )
                    AboutTextBlock(
                      onOpenGallery = { onNavigateTab(BarberTab.GALLERY) },
                      modifier = Modifier.fillMaxWidth(),
                    )
                  }
                }
              }
            }
          }
        }
      }
    }

    // 3. FOTOS EM DESTAQUE (CORTES, AMBIENTE E TRADIÇÃO — MUITO VISÍVEIS)
    item {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(bottom = 22.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        Column(
          modifier = Modifier
            .widthIn(max = 720.dp)
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        ) {
          SectionHeader(
            eyebrow = "Cortes & Ambiente Real",
            title = "Galeria em Destaque",
            subtitle = "Toque em qualquer fotografia para visualizar em tamanho completo",
          )
        }

        Spacer(modifier = Modifier.height(14.dp))

        val featuredPhotos = BarberCatalog.galleryPhotos

        LazyRow(
          contentPadding = PaddingValues(horizontal = 16.dp),
          horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
          items(featuredPhotos, key = { it.id }) { photo ->
            val isBrandGraphic = photo.id == "brand_poles" || photo.id == "brand_crest"
            Surface(
              modifier = Modifier
                .width(280.dp)
                .border(1.5.dp, AgedBronze, RoundedCornerShape(10.dp))
                .clip(RoundedCornerShape(10.dp))
                .clickable { onOpenPhoto(photo) }
                .testTag("featured_photo_${photo.id}"),
              color = MaterialTheme.colorScheme.surface,
              shadowElevation = 3.dp,
            ) {
              Column {
                Box(
                  modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp)
                    .background(if (photo.id == "brand_poles") CreamPaper else EspressoDark)
                ) {
                  Image(
                    painter = painterResource(id = photo.imageRes),
                    contentDescription = photo.title,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = if (isBrandGraphic) ContentScale.Fit else ContentScale.Crop,
                    alignment = Alignment.TopCenter,
                  )
                }
                Column(modifier = Modifier.padding(12.dp)) {
                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                  ) {
                    Text(
                      text = photo.title,
                      style = MaterialTheme.typography.titleMedium,
                      color = MaterialTheme.colorScheme.onSurface,
                      maxLines = 1,
                      overflow = TextOverflow.Ellipsis,
                      modifier = Modifier.weight(1f),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                      imageVector = Icons.Default.ZoomIn,
                      contentDescription = "Ampliar ${photo.title}",
                      tint = CoffeeBrown,
                      modifier = Modifier.size(16.dp),
                    )
                  }
                  Spacer(modifier = Modifier.height(2.dp))
                  Text(
                    text = photo.caption,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                  )
                }
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Antes & Depois destaque direto na tela inicial
        val beforePhoto = BarberCatalog.galleryPhotos.first { it.id == "before_shop" }
        val afterPhoto = BarberCatalog.galleryPhotos.first { it.id == "fade_after" }
        Column(
          modifier = Modifier
            .widthIn(max = 720.dp)
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
        ) {
          VintagePosterFrame {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = "ANTES & DEPOIS",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary,
              )
              VintageSealBadge(
                text = "DEGRADÊ REAL",
                containerColor = DarkOlive,
                contentColor = CreamPaper,
              )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              listOf("ANTES" to beforePhoto, "DEPOIS" to afterPhoto).forEach { (label, photo) ->
                Column(
                  modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(8.dp))
                    .border(1.5.dp, AgedBronze, RoundedCornerShape(8.dp))
                    .clickable { onOpenPhoto(photo) }
                    .testTag("home_compare_${label.lowercase()}")
                ) {
                  Image(
                    painter = painterResource(id = photo.imageRes),
                    contentDescription = "$label - ${photo.title}",
                    modifier = Modifier
                      .fillMaxWidth()
                      .height(210.dp),
                    contentScale = ContentScale.Crop,
                    alignment = Alignment.TopCenter,
                  )
                  Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = EspressoDark,
                  ) {
                    Text(
                      text = label,
                      style = MaterialTheme.typography.labelSmall,
                      color = AntiqueGold,
                      textAlign = TextAlign.Center,
                      modifier = Modifier.padding(vertical = 6.dp),
                    )
                  }
                }
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(12.dp))
        TextButton(
          onClick = { onNavigateTab(BarberTab.GALLERY) },
          modifier = Modifier
            .minimumInteractiveComponentSize()
            .testTag("home_view_all_gallery"),
        ) {
          Icon(
            imageVector = Icons.Default.PhotoLibrary,
            contentDescription = null,
            tint = CoffeeBrown,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = "VER GALERIA COMPLETA",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
          )
          Spacer(modifier = Modifier.width(4.dp))
          Icon(
            imageVector = Icons.Default.ArrowForward,
            contentDescription = null,
            tint = CoffeeBrown,
            modifier = Modifier.size(16.dp),
          )
        }
      }
    }

    // 4. PRODUTOS DON PELO & SERVIÇOS RESUMO
    item {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp)
          .padding(bottom = 26.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        Column(modifier = Modifier.widthIn(max = 720.dp).fillMaxWidth()) {
          SectionHeader(
            eyebrow = "Cuidados Masculinos",
            title = "Produtos para Cuidar do Seu Estilo",
            subtitle = "Linha Don Pelo disponível na barbearia",
          )
          Spacer(modifier = Modifier.height(14.dp))

          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            BarberCatalog.products.forEach { product ->
              Surface(
                modifier = Modifier
                  .weight(1f)
                  .border(1.5.dp, AgedBronze, RoundedCornerShape(10.dp))
                  .clip(RoundedCornerShape(10.dp))
                  .clickable { onNavigateTab(BarberTab.SERVICES) }
                  .testTag("home_product_${product.id}"),
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 2.dp,
              ) {
                Column(
                  modifier = Modifier.padding(10.dp),
                  horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                  Box(
                    modifier = Modifier
                      .fillMaxWidth()
                      .height(250.dp)
                      .clip(RoundedCornerShape(6.dp))
                      .background(CreamPaper)
                      .border(1.dp, AgedBronze.copy(alpha = 0.4f), RoundedCornerShape(6.dp)),
                    contentAlignment = Alignment.Center,
                  ) {
                    Image(
                      painter = painterResource(id = product.imageRes),
                      contentDescription = product.title,
                      modifier = Modifier
                        .fillMaxSize()
                        .padding(6.dp),
                      contentScale = ContentScale.Fit,
                    )
                  }
                  Spacer(modifier = Modifier.height(8.dp))
                  Text(
                    text = product.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                  )
                  Spacer(modifier = Modifier.height(4.dp))
                  Text(
                    text = product.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                  )
                }
              }
            }
          }

          Spacer(modifier = Modifier.height(14.dp))
          Button(
            onClick = { onNavigateTab(BarberTab.SERVICES) },
            modifier = Modifier
              .fillMaxWidth()
              .minimumInteractiveComponentSize()
              .testTag("home_go_catalog_button"),
            colors = ButtonDefaults.buttonColors(
              containerColor = DarkOlive,
              contentColor = CreamPaper,
            ),
            shape = RoundedCornerShape(6.dp),
          ) {
            Text(
              text = "VER CARDÁPIO DE SERVIÇOS E PRODUTOS",
              style = MaterialTheme.typography.labelLarge,
            )
          }
        }
      }
    }

    // 5. RODAPÉ CLÁSSICO
    item {
      VintageFooter(
        config = config,
        onNavigateTab = onNavigateTab,
        onOpenWhatsApp = onOpenWhatsApp,
        onOpenInstagram = onOpenInstagram,
        onOpenMaps = onOpenMaps,
      )
    }
  }
}

@Composable
private fun WillitonPhotoFrame(
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Box(
    modifier = modifier
      .border(2.dp, AgedBronze, RoundedCornerShape(8.dp))
      .clip(RoundedCornerShape(8.dp))
      .clickable(onClick = onClick)
      .testTag("williton_portrait_photo"),
  ) {
    Image(
      painter = painterResource(id = R.drawable.photo_williton),
      contentDescription = "Williton Martins, barbeiro da Barber Shop Central",
      modifier = Modifier.fillMaxSize(),
      contentScale = ContentScale.Crop,
      alignment = Alignment.TopCenter,
    )
  }
}

@Composable
private fun AboutTextBlock(
  onOpenGallery: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(10.dp)) {
    VintageSealBadge(
      text = "WILLITON MARTINS • BARBEIRO",
      containerColor = DarkOlive,
      contentColor = CreamPaper,
    )
    Text(
      text = "“Na Barber Shop Central, tradição e estilo se encontram. Um espaço dedicado ao cuidado masculino, com atenção aos detalhes, atendimento personalizado e cortes que valorizam sua identidade.”",
      style = MaterialTheme.typography.bodyLarge,
      color = MaterialTheme.colorScheme.onSurface,
    )
    Text(
      text = "Cada cliente é atendido com calma, precisão na navalha e respeito ao estilo clássico de barbearia.",
      style = MaterialTheme.typography.bodyMedium,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
    OutlinedButton(
      onClick = onOpenGallery,
      modifier = Modifier
        .minimumInteractiveComponentSize()
        .testTag("about_gallery_button"),
      border = BorderStroke(1.dp, AgedBronze),
      shape = RoundedCornerShape(6.dp),
    ) {
      Text(
        text = "VER FOTOS DO TRABALHO",
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.primary,
      )
    }
  }
}
