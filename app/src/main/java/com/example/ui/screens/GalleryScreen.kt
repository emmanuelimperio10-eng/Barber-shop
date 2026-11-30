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
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.BarberCatalog
import com.example.data.GalleryCategory
import com.example.data.GalleryPhoto
import com.example.data.ShopConfig
import com.example.ui.BarberTab
import com.example.ui.components.SectionHeader
import com.example.ui.components.VintageFooter
import com.example.ui.components.VintagePosterFrame
import com.example.ui.components.VintageSealBadge
import com.example.ui.theme.AgedBronze
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.CoffeeBrown
import com.example.ui.theme.CreamPaper
import com.example.ui.theme.DarkOlive
import com.example.ui.theme.EspressoDark
import com.example.ui.theme.InkOnDark

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GalleryScreen(
  config: ShopConfig,
  selectedCategory: GalleryCategory,
  onSelectCategory: (GalleryCategory) -> Unit,
  onOpenPhoto: (GalleryPhoto) -> Unit,
  onNavigateTab: (BarberTab) -> Unit,
  onOpenWhatsApp: () -> Unit,
  onOpenInstagram: () -> Unit,
  onOpenMaps: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val filteredPhotos = remember(selectedCategory) {
    if (selectedCategory == GalleryCategory.ALL) {
      BarberCatalog.galleryPhotos
    } else {
      BarberCatalog.galleryPhotos.filter { it.category == selectedCategory }
    }
  }

  val beforePhoto = remember { BarberCatalog.galleryPhotos.first { it.id == "before_shop" } }
  val afterPhoto = remember { BarberCatalog.galleryPhotos.first { it.id == "fade_after" } }

  LazyColumn(
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background),
    contentPadding = PaddingValues(bottom = 0.dp),
  ) {
    item {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        Column(modifier = Modifier.widthIn(max = 760.dp).fillMaxWidth()) {
          SectionHeader(
            eyebrow = "Editorial Vintage",
            title = "Galeria da Barbearia",
            subtitle = "Cortes realizados, degradês, ambiente e ferramentas — toque para ampliar",
          )

          Spacer(modifier = Modifier.height(14.dp))

          // Filter Pills
          FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            GalleryCategory.entries.forEach { category ->
              FilterChip(
                selected = selectedCategory == category,
                onClick = { onSelectCategory(category) },
                label = { Text(category.label) },
                modifier = Modifier
                  .minimumInteractiveComponentSize()
                  .testTag("gallery_filter_${category.name.lowercase()}"),
                colors = FilterChipDefaults.filterChipColors(
                  selectedContainerColor = CoffeeBrown,
                  selectedLabelColor = AntiqueGold,
                ),
              )
            }
          }

          Spacer(modifier = Modifier.height(16.dp))

          // Side-by-side Antes & Depois Transformation Card when viewing Todos or Cortes
          if (selectedCategory == GalleryCategory.ALL || selectedCategory == GalleryCategory.HAIRCUTS) {
            VintagePosterFrame {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Text(
                  text = "TRANSFORMAÇÃO REAL",
                  style = MaterialTheme.typography.titleSmall,
                  color = MaterialTheme.colorScheme.primary,
                )
                VintageSealBadge(
                  text = "ANTES & DEPOIS",
                  containerColor = DarkOlive,
                  contentColor = CreamPaper,
                )
              }
              Spacer(modifier = Modifier.height(10.dp))

              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                ComparisonPhotoTile(
                  label = "ANTES",
                  photo = beforePhoto,
                  onClick = { onOpenPhoto(beforePhoto) },
                  modifier = Modifier.weight(1f),
                )
                ComparisonPhotoTile(
                  label = "DEPOIS (DEGRADÊ)",
                  photo = afterPhoto,
                  onClick = { onOpenPhoto(afterPhoto) },
                  modifier = Modifier.weight(1f),
                )
              }
              Spacer(modifier = Modifier.height(8.dp))
              Text(
                text = "Degradê limpo com acabamento na régua. Ao fundo, cadeira clássica e sofá da Barber Shop Central.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
            Spacer(modifier = Modifier.height(18.dp))
          }

          // Large High-Visibility Editorial Gallery Cards
          BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
            val twoColumns = maxWidth >= 560.dp
            if (twoColumns) {
              Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                filteredPhotos.chunked(2).forEach { rowPhotos ->
                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                  ) {
                    rowPhotos.forEach { photo ->
                      EditorialPhotoCard(
                        photo = photo,
                        onClick = { onOpenPhoto(photo) },
                        modifier = Modifier.weight(1f),
                      )
                    }
                    if (rowPhotos.size == 1) {
                      Spacer(modifier = Modifier.weight(1f))
                    }
                  }
                }
              }
            } else {
              Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                filteredPhotos.forEach { photo ->
                  EditorialPhotoCard(
                    photo = photo,
                    onClick = { onOpenPhoto(photo) },
                    modifier = Modifier.fillMaxWidth(),
                  )
                }
              }
            }
          }
        }
      }
    }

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
private fun ComparisonPhotoTile(
  label: String,
  photo: GalleryPhoto,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(
    modifier = modifier
      .clip(RoundedCornerShape(8.dp))
      .border(1.5.dp, AgedBronze, RoundedCornerShape(8.dp))
      .clickable(onClick = onClick)
      .testTag("comparison_${label.lowercase().replace(" ", "_")}"),
  ) {
    Image(
      painter = painterResource(id = photo.imageRes),
      contentDescription = "$label - ${photo.title}",
      modifier = Modifier
        .fillMaxWidth()
        .height(250.dp),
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
        modifier = Modifier.padding(vertical = 6.dp, horizontal = 4.dp),
      )
    }
  }
}

@Composable
private fun EditorialPhotoCard(
  photo: GalleryPhoto,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier = modifier
      .border(1.5.dp, AgedBronze, RoundedCornerShape(10.dp))
      .clip(RoundedCornerShape(10.dp))
      .clickable(onClick = onClick)
      .testTag("gallery_photo_${photo.id}"),
    color = MaterialTheme.colorScheme.surface,
    shadowElevation = 3.dp,
  ) {
    Column(modifier = Modifier.padding(8.dp)) {
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .clip(RoundedCornerShape(6.dp))
          .border(1.dp, AgedBronze.copy(alpha = 0.6f), RoundedCornerShape(6.dp)),
      ) {
        val contentScale = if (photo.id == "brand_poles" || photo.id == "brand_crest") {
          ContentScale.Fit
        } else {
          ContentScale.Crop
        }
        val bgColor = if (photo.id == "brand_poles") CreamPaper else EspressoDark
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .height(350.dp)
            .background(bgColor),
        ) {
          Image(
            painter = painterResource(id = photo.imageRes),
            contentDescription = photo.title,
            modifier = Modifier.fillMaxSize(),
            contentScale = contentScale,
            alignment = Alignment.TopCenter,
          )
        }
      }

      Column(modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = photo.category.label.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = AgedBronze,
          )
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Default.ZoomIn,
              contentDescription = "Ampliar foto",
              tint = CoffeeBrown,
              modifier = Modifier.size(15.dp),
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = "Ampliar",
              style = MaterialTheme.typography.labelSmall,
              color = CoffeeBrown,
            )
          }
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
          text = photo.title,
          style = MaterialTheme.typography.titleLarge,
          color = MaterialTheme.colorScheme.onSurface,
        )
        Spacer(modifier = Modifier.height(3.dp))
        Text(
          text = photo.caption,
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }
  }
}
