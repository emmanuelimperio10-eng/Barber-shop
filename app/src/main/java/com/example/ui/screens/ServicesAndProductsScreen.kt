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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.BarberCatalog
import com.example.data.BarberProduct
import com.example.data.BarberService
import com.example.data.ServiceCategory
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
fun ServicesAndProductsScreen(
  config: ShopConfig,
  onBookService: (BarberService) -> Unit,
  onInquireProduct: (BarberProduct) -> Unit,
  onOpenOwnerSettings: () -> Unit,
  onNavigateTab: (BarberTab) -> Unit,
  onOpenWhatsApp: () -> Unit,
  onOpenInstagram: () -> Unit,
  onOpenMaps: () -> Unit,
  modifier: Modifier = Modifier,
) {
  var selectedCategory by remember { mutableStateOf<ServiceCategory?>(null) }
  val visibleServices = remember(selectedCategory) {
    if (selectedCategory == null) {
      BarberCatalog.services
    } else {
      BarberCatalog.services.filter { it.category == selectedCategory }
    }
  }

  LazyColumn(
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background),
    contentPadding = PaddingValues(bottom = 0.dp),
  ) {
    // 1. SERVIÇOS E PREÇOS (CARDÁPIO VINTAGE)
    item {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        Column(modifier = Modifier.widthIn(max = 720.dp).fillMaxWidth()) {
          SectionHeader(
            eyebrow = "Cardápio Clássico",
            title = "Serviços e Preços",
            subtitle = "Todos os serviços com valores transparentes — toque para agendar",
          )
          Spacer(modifier = Modifier.height(14.dp))

          FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            FilterChip(
              selected = selectedCategory == null,
              onClick = { selectedCategory = null },
              label = { Text("Todos (13)") },
              modifier = Modifier
                .minimumInteractiveComponentSize()
                .testTag("filter_service_all"),
              colors = FilterChipDefaults.filterChipColors(
                selectedContainerColor = CoffeeBrown,
                selectedLabelColor = AntiqueGold,
              ),
            )
            ServiceCategory.entries.forEach { category ->
              FilterChip(
                selected = selectedCategory == category,
                onClick = {
                  selectedCategory = if (selectedCategory == category) null else category
                },
                label = { Text(category.label) },
                modifier = Modifier
                  .minimumInteractiveComponentSize()
                  .testTag("filter_service_${category.name.lowercase()}"),
                colors = FilterChipDefaults.filterChipColors(
                  selectedContainerColor = CoffeeBrown,
                  selectedLabelColor = AntiqueGold,
                ),
              )
            }
          }

          Spacer(modifier = Modifier.height(14.dp))

          VintagePosterFrame {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = "TABELA DE SERVIÇOS",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary,
              )
              VintageSealBadge(
                text = "ATENDIMENTO ~30 MIN",
                containerColor = DarkOlive,
                contentColor = CreamPaper,
              )
            }

            Spacer(modifier = Modifier.height(12.dp))

            visibleServices.forEachIndexed { index, service ->
              ServiceMenuRow(
                service = service,
                onBook = { onBookService(service) },
              )
              if (index < visibleServices.lastIndex) {
                HorizontalDivider(
                  modifier = Modifier.padding(vertical = 10.dp),
                  color = AgedBronze.copy(alpha = 0.35f),
                )
              }
            }
          }
        }
      }
    }

    // 2. PRODUTOS PARA CUIDAR DO SEU ESTILO (DON PELO)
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
            eyebrow = "Linha Masculina Exclusiva",
            title = "Produtos Para Cuidar do Seu Estilo",
            subtitle = "Produtos originais disponíveis diretamente na barbearia",
          )
          Spacer(modifier = Modifier.height(14.dp))

          val productPrices = mapOf(
            "don_pelo_minoxidil" to config.minoxidilPrice,
            "don_pelo_escurecedor" to config.escurecedorPrice,
          )

          Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            BarberCatalog.products.forEach { product ->
              val editablePrice = productPrices[product.id] ?: "Sob consulta"
              ProductShowcaseCard(
                product = product,
                priceLabel = editablePrice,
                onConsult = { onInquireProduct(product) },
              )
            }
          }

          Spacer(modifier = Modifier.height(10.dp))
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
          ) {
            TextButton(
              onClick = onOpenOwnerSettings,
              modifier = Modifier
                .minimumInteractiveComponentSize()
                .testTag("edit_product_prices_button"),
            ) {
              Icon(
                imageVector = Icons.Default.Edit,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(16.dp),
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "Área do Proprietário: Editar preços dos produtos",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
              )
            }
          }
        }
      }
    }

    // 3. RODAPÉ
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
private fun ServiceMenuRow(
  service: BarberService,
  onBook: () -> Unit,
) {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(6.dp))
      .clickable(onClick = onBook)
      .padding(vertical = 4.dp)
      .testTag("service_row_${service.id}"),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Column(modifier = Modifier.weight(1f)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = service.name,
          style = MaterialTheme.typography.titleMedium,
          color = MaterialTheme.colorScheme.onSurface,
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = "····························",
          style = MaterialTheme.typography.bodySmall,
          color = AgedBronze.copy(alpha = 0.7f),
          maxLines = 1,
          overflow = TextOverflow.Clip,
          modifier = Modifier.weight(1f),
        )
        Spacer(modifier = Modifier.width(6.dp))
        Surface(
          color = EspressoDark,
          shape = RoundedCornerShape(4.dp),
          border = BorderStroke(1.dp, AgedBronze),
        ) {
          Text(
            text = service.priceLabel,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = AntiqueGold,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
          )
        }
      }
      Spacer(modifier = Modifier.height(4.dp))
      Text(
        text = service.description,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
      Spacer(modifier = Modifier.height(6.dp))
      Row(
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Icon(
          imageVector = Icons.Default.CalendarMonth,
          contentDescription = null,
          tint = DarkOlive,
          modifier = Modifier.size(14.dp),
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
          text = "Agendar este serviço",
          style = MaterialTheme.typography.labelMedium,
          color = DarkOlive,
        )
      }
    }
  }
}

@Composable
private fun ProductShowcaseCard(
  product: BarberProduct,
  priceLabel: String,
  onConsult: () -> Unit,
) {
  VintagePosterFrame {
    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
      val wide = maxWidth >= 480.dp
      if (wide) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(16.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          ProductBottlePhotoBox(
            product = product,
            modifier = Modifier
              .width(200.dp)
              .height(290.dp),
          )
          ProductDetailsColumn(
            product = product,
            priceLabel = priceLabel,
            onConsult = onConsult,
            modifier = Modifier.weight(1f),
          )
        }
      } else {
        Column(
          modifier = Modifier.fillMaxWidth(),
          verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          ProductBottlePhotoBox(
            product = product,
            modifier = Modifier
              .fillMaxWidth()
              .height(295.dp),
          )
          ProductDetailsColumn(
            product = product,
            priceLabel = priceLabel,
            onConsult = onConsult,
            modifier = Modifier.fillMaxWidth(),
          )
        }
      }
    }
  }
}

@Composable
private fun ProductBottlePhotoBox(
  product: BarberProduct,
  modifier: Modifier = Modifier,
) {
  Box(
    modifier = modifier
      .clip(RoundedCornerShape(8.dp))
      .background(CreamPaper)
      .border(1.5.dp, AgedBronze, RoundedCornerShape(8.dp)),
    contentAlignment = Alignment.Center,
  ) {
    Image(
      painter = painterResource(id = product.imageRes),
      contentDescription = product.title,
      modifier = Modifier
        .fillMaxSize()
        .padding(8.dp),
      contentScale = ContentScale.Fit,
    )
    Surface(
      modifier = Modifier
        .align(Alignment.TopEnd)
        .padding(8.dp),
      color = EspressoDark,
      shape = RoundedCornerShape(4.dp),
      border = BorderStroke(1.dp, AgedBronze),
    ) {
      Text(
        text = product.volumeLabel,
        style = MaterialTheme.typography.labelSmall,
        color = AntiqueGold,
        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
      )
    }
  }
}

@Composable
private fun ProductDetailsColumn(
  product: BarberProduct,
  priceLabel: String,
  onConsult: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
    VintageSealBadge(text = "DISPONÍVEL NA BARBEARIA")
    Text(
      text = product.title,
      style = MaterialTheme.typography.headlineMedium,
      color = MaterialTheme.colorScheme.onSurface,
    )
    Text(
      text = product.subtitle,
      style = MaterialTheme.typography.titleMedium,
      color = MaterialTheme.colorScheme.primary,
    )

    product.packagingHighlights.forEach { bullet ->
      Row(
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        Icon(
          imageVector = Icons.Default.Check,
          contentDescription = null,
          tint = DarkOlive,
          modifier = Modifier
            .padding(top = 2.dp)
            .size(16.dp),
        )
        Text(
          text = bullet,
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }

    Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Text(
        text = "Valor:",
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
      Surface(
        color = EspressoDark,
        shape = RoundedCornerShape(4.dp),
        border = BorderStroke(1.dp, AgedBronze),
      ) {
        Text(
          text = priceLabel,
          style = MaterialTheme.typography.labelLarge,
          color = AntiqueGold,
          modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
        )
      }
    }

    Spacer(modifier = Modifier.height(4.dp))
    Button(
      onClick = onConsult,
      modifier = Modifier
        .fillMaxWidth()
        .minimumInteractiveComponentSize()
        .testTag("consult_product_${product.id}"),
      colors = ButtonDefaults.buttonColors(
        containerColor = CoffeeBrown,
        contentColor = InkOnDark,
      ),
      shape = RoundedCornerShape(6.dp),
    ) {
      Icon(
        imageVector = Icons.Default.Phone,
        contentDescription = null,
        tint = AntiqueGold,
        modifier = Modifier.size(18.dp),
      )
      Spacer(modifier = Modifier.width(8.dp))
      Text(
        text = "CONSULTAR DISPONIBILIDADE",
        style = MaterialTheme.typography.labelLarge,
        textAlign = TextAlign.Center,
      )
    }
  }
}
