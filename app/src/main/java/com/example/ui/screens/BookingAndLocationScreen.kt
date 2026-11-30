package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.BarberCatalog
import com.example.data.BarberService
import com.example.data.ShopConfig
import com.example.ui.BarberTab
import com.example.ui.BarberUiState
import com.example.ui.components.QrCodeCard
import com.example.ui.components.SectionHeader
import com.example.ui.components.VintageFooter
import com.example.ui.components.VintagePosterFrame
import com.example.ui.components.VintageSealBadge
import com.example.ui.theme.AgedBronze
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.BarberRed
import com.example.ui.theme.CoffeeBrown
import com.example.ui.theme.CreamPaper
import com.example.ui.theme.DarkOlive
import com.example.ui.theme.EspressoDark
import com.example.ui.theme.InkOnDark
import com.example.ui.theme.WarmSand

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun BookingAndLocationScreen(
  uiState: BarberUiState,
  config: ShopConfig,
  messagePreview: String,
  onSelectService: (BarberService) -> Unit,
  onClientNameChange: (String) -> Unit,
  onSelectDay: (String) -> Unit,
  onSelectTime: (String) -> Unit,
  onNotesChange: (String) -> Unit,
  onSubmitWhatsAppBooking: () -> Unit,
  onOpenOwnerSettings: () -> Unit,
  onOpenMaps: () -> Unit,
  onOpenGoogleReview: () -> Unit,
  onNavigateTab: (BarberTab) -> Unit,
  onOpenWhatsApp: () -> Unit,
  onOpenInstagram: () -> Unit,
  modifier: Modifier = Modifier,
) {
  var serviceDropdownExpanded by remember { mutableStateOf(false) }
  val days = remember {
    listOf("Segunda-feira", "Terça-feira", "Quarta-feira", "Quinta-feira", "Sexta-feira", "Sábado")
  }

  LazyColumn(
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background),
    contentPadding = PaddingValues(bottom = 0.dp),
  ) {
    // 1. AGENDAMENTO VIA WHATSAPP
    item {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        Column(modifier = Modifier.widthIn(max = 720.dp).fillMaxWidth()) {
          SectionHeader(
            eyebrow = "Reserve Seu Horário",
            title = "Agendamento",
            subtitle = "Escolha serviço, nome e horário para enviar direto no WhatsApp de Williton",
          )
          Spacer(modifier = Modifier.height(14.dp))

          VintagePosterFrame {
            Text(
              text = "1. ESCOLHA O SERVIÇO",
              style = MaterialTheme.typography.labelLarge,
              color = MaterialTheme.colorScheme.primary,
            )
            Spacer(modifier = Modifier.height(8.dp))

            ExposedDropdownMenuBox(
              expanded = serviceDropdownExpanded,
              onExpandedChange = { serviceDropdownExpanded = it },
              modifier = Modifier.fillMaxWidth(),
            ) {
              OutlinedTextField(
                value = "${uiState.selectedService.name} — ${uiState.selectedService.priceLabel}",
                onValueChange = {},
                readOnly = true,
                label = { Text("Serviço desejado") },
                trailingIcon = {
                  ExposedDropdownMenuDefaults.TrailingIcon(expanded = serviceDropdownExpanded)
                },
                modifier = Modifier
                  .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                  .fillMaxWidth()
                  .testTag("booking_service_dropdown"),
              )
              ExposedDropdownMenu(
                expanded = serviceDropdownExpanded,
                onDismissRequest = { serviceDropdownExpanded = false },
              ) {
                BarberCatalog.services.forEach { service ->
                  DropdownMenuItem(
                    text = {
                      Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                      ) {
                        Text(service.name)
                        Text(
                          text = service.priceLabel,
                          color = MaterialTheme.colorScheme.primary,
                        )
                      }
                    },
                    onClick = {
                      onSelectService(service)
                      serviceDropdownExpanded = false
                    },
                  )
                }
              }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
              text = "2. SEU NOME",
              style = MaterialTheme.typography.labelLarge,
              color = MaterialTheme.colorScheme.primary,
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
              value = uiState.clientName,
              onValueChange = onClientNameChange,
              label = { Text("Informe seu nome") },
              leadingIcon = {
                Icon(imageVector = Icons.Default.Person, contentDescription = null)
              },
              singleLine = true,
              modifier = Modifier
                .fillMaxWidth()
                .testTag("booking_name_input"),
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
              text = "3. DIA E HORÁRIO DESEJADO",
              style = MaterialTheme.typography.labelLarge,
              color = MaterialTheme.colorScheme.primary,
            )
            Spacer(modifier = Modifier.height(8.dp))

            FlowRow(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              days.forEach { day ->
                FilterChip(
                  selected = uiState.selectedDay == day,
                  onClick = { onSelectDay(day) },
                  label = { Text(day.removeSuffix("-feira")) },
                  modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("booking_day_${day.lowercase()}"),
                  colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = DarkOlive,
                    selectedLabelColor = CreamPaper,
                  ),
                )
              }
            }

            Spacer(modifier = Modifier.height(10.dp))

            FlowRow(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              config.timeSlots.forEach { slot ->
                FilterChip(
                  selected = uiState.selectedTime == slot,
                  onClick = { onSelectTime(slot) },
                  label = { Text(slot) },
                  modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("booking_time_${slot.replace(":", "")}"),
                  colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = CoffeeBrown,
                    selectedLabelColor = AntiqueGold,
                  ),
                )
              }
            }

            Spacer(modifier = Modifier.height(12.dp))
            OutlinedTextField(
              value = uiState.customNotes,
              onValueChange = onNotesChange,
              label = { Text("Observação opcional (ex.: estilo do degradê)") },
              singleLine = true,
              modifier = Modifier
                .fillMaxWidth()
                .testTag("booking_notes_input"),
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Message Preview Plaque
            Surface(
              modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, AgedBronze.copy(alpha = 0.6f), RoundedCornerShape(8.dp)),
              color = WarmSand.copy(alpha = 0.55f),
              shape = RoundedCornerShape(8.dp),
            ) {
              Column(modifier = Modifier.padding(12.dp)) {
                Text(
                  text = "PRÉVIA DA MENSAGEM NO WHATSAPP",
                  style = MaterialTheme.typography.labelSmall,
                  color = CoffeeBrown,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                  text = messagePreview,
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurface,
                )
              }
            }

            Spacer(modifier = Modifier.height(14.dp))

            if (config.sanitizedWhatsappDigits.isEmpty()) {
              Surface(
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(bottom = 10.dp)
                  .border(1.dp, AgedBronze, RoundedCornerShape(6.dp)),
                color = EspressoDark,
                shape = RoundedCornerShape(6.dp),
              ) {
                Row(
                  modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                  Text(
                    text = "Número de WhatsApp ainda não configurado pelo proprietário.",
                    style = MaterialTheme.typography.bodySmall,
                    color = InkOnDark,
                    modifier = Modifier.weight(1f),
                  )
                  TextButton(
                    onClick = onOpenOwnerSettings,
                    modifier = Modifier
                      .minimumInteractiveComponentSize()
                      .testTag("configure_whatsapp_prompt_button"),
                  ) {
                    Text(
                      text = "Configurar",
                      style = MaterialTheme.typography.labelMedium,
                      color = AntiqueGold,
                    )
                  }
                }
              }
            }

            Button(
              onClick = onSubmitWhatsAppBooking,
              modifier = Modifier
                .fillMaxWidth()
                .minimumInteractiveComponentSize()
                .testTag("whatsapp_booking_submit_button"),
              colors = ButtonDefaults.buttonColors(
                containerColor = DarkOlive,
                contentColor = CreamPaper,
              ),
              shape = RoundedCornerShape(6.dp),
            ) {
              Icon(
                imageVector = Icons.Default.Phone,
                contentDescription = null,
                tint = AntiqueGold,
                modifier = Modifier.size(20.dp),
              )
              Spacer(modifier = Modifier.width(8.dp))
              Text(
                text = "SOLICITAR AGENDAMENTO NO WHATSAPP",
                style = MaterialTheme.typography.labelLarge,
                textAlign = TextAlign.Center,
              )
            }
          }
        }
      }
    }

    // 2. HORÁRIOS DE FUNCIONAMENTO
    item {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp)
          .padding(bottom = 22.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        Column(modifier = Modifier.widthIn(max = 720.dp).fillMaxWidth()) {
          SectionHeader(
            eyebrow = "Atendimento",
            title = "Horários de Funcionamento",
          )
          Spacer(modifier = Modifier.height(14.dp))

          VintagePosterFrame {
            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              Icon(
                imageVector = Icons.Default.AccessTime,
                contentDescription = null,
                tint = CoffeeBrown,
                modifier = Modifier.size(24.dp),
              )
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = config.weekdayHours,
                  style = MaterialTheme.typography.titleMedium,
                  color = MaterialTheme.colorScheme.onSurface,
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                  text = config.durationNote,
                  style = MaterialTheme.typography.bodyMedium,
                  color = DarkOlive,
                )
              }
            }

            Spacer(modifier = Modifier.height(12.dp))
            Text(
              text = config.saturdayHours,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
              text = config.sundayHours,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            Spacer(modifier = Modifier.height(10.dp))
            OutlinedButton(
              onClick = onOpenOwnerSettings,
              modifier = Modifier
                .minimumInteractiveComponentSize()
                .testTag("edit_hours_button"),
              border = BorderStroke(1.dp, AgedBronze),
              shape = RoundedCornerShape(6.dp),
            ) {
              Icon(
                imageVector = Icons.Default.Edit,
                contentDescription = null,
                tint = CoffeeBrown,
                modifier = Modifier.size(16.dp),
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "EDITAR HORÁRIOS (PROPRIETÁRIO)",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
              )
            }
          }
        }
      }
    }

    // 3. LOCALIZAÇÃO & MAPA
    item {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp)
          .padding(bottom = 22.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        Column(modifier = Modifier.widthIn(max = 720.dp).fillMaxWidth()) {
          SectionHeader(
            eyebrow = "Cabo de Santo Agostinho • PE",
            title = "Localização",
            subtitle = "Venha conhecer a Barber Shop Central pessoalmente",
          )
          Spacer(modifier = Modifier.height(14.dp))

          VintagePosterFrame {
            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              Icon(
                imageVector = Icons.Default.LocationOn,
                contentDescription = null,
                tint = BarberRed,
                modifier = Modifier.size(26.dp),
              )
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = "Barber Shop Central",
                  style = MaterialTheme.typography.titleLarge,
                  color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                  text = config.address,
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Stylized Vintage Map Preview Card
            Box(
              modifier = Modifier
                .fillMaxWidth()
                .height(170.dp)
                .border(1.5.dp, AgedBronze, RoundedCornerShape(8.dp))
                .background(WarmSand, RoundedCornerShape(8.dp)),
              contentAlignment = Alignment.Center,
            ) {
              Canvas(modifier = Modifier.fillMaxSize()) {
                val gridColor = AgedBronze.copy(alpha = 0.28f)
                val step = 34.dp.toPx()
                var x = step
                while (x < size.width) {
                  drawLine(gridColor, Offset(x, 0f), Offset(x, size.height), strokeWidth = 1.dp.toPx())
                  x += step
                }
                var y = step
                while (y < size.height) {
                  drawLine(gridColor, Offset(0f, y), Offset(size.width, y), strokeWidth = 1.dp.toPx())
                  y += step
                }
                // Classic diagonal avenue
                drawLine(
                  color = CoffeeBrown.copy(alpha = 0.35f),
                  start = Offset(0f, size.height * 0.72f),
                  end = Offset(size.width, size.height * 0.25f),
                  strokeWidth = 6.dp.toPx(),
                )
                drawLine(
                  color = CoffeeBrown.copy(alpha = 0.25f),
                  start = Offset(size.width * 0.22f, 0f),
                  end = Offset(size.width * 0.68f, size.height),
                  strokeWidth = 4.dp.toPx(),
                )
              }

              Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Surface(
                  color = EspressoDark,
                  shape = CircleShape,
                  border = BorderStroke(2.dp, AntiqueGold),
                  shadowElevation = 4.dp,
                ) {
                  Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = "Localização Barber Shop Central",
                    tint = AntiqueGold,
                    modifier = Modifier
                      .padding(10.dp)
                      .size(28.dp),
                  )
                }
                Spacer(modifier = Modifier.height(6.dp))
                VintageSealBadge(text = "BARBER SHOP CENTRAL • CABO DE SANTO AGOSTINHO")
              }
            }

            Spacer(modifier = Modifier.height(14.dp))
            Button(
              onClick = onOpenMaps,
              modifier = Modifier
                .fillMaxWidth()
                .minimumInteractiveComponentSize()
                .testTag("open_google_maps_button"),
              colors = ButtonDefaults.buttonColors(
                containerColor = CoffeeBrown,
                contentColor = InkOnDark,
              ),
              shape = RoundedCornerShape(6.dp),
            ) {
              Icon(
                imageVector = Icons.Default.Map,
                contentDescription = null,
                tint = AntiqueGold,
                modifier = Modifier.size(18.dp),
              )
              Spacer(modifier = Modifier.width(8.dp))
              Text(
                text = "ABRIR NO GOOGLE MAPS",
                style = MaterialTheme.typography.labelLarge,
              )
            }
          }
        }
      }
    }

    // 4. AVALIAÇÕES DO GOOGLE + QR CODE REAL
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
            eyebrow = "Sua Opinião Vale Muito",
            title = "Avaliações no Google",
          )
          Spacer(modifier = Modifier.height(14.dp))

          VintagePosterFrame(containerColor = EspressoDark) {
            BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
              val wide = maxWidth >= 500.dp
              if (wide) {
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.spacedBy(18.dp),
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  ReviewMessageColumn(
                    onOpenGoogleReview = onOpenGoogleReview,
                    modifier = Modifier.weight(1f),
                  )
                  QrCodeCard(url = config.googleReviewUrl)
                }
              } else {
                Column(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalAlignment = Alignment.CenterHorizontally,
                  verticalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                  ReviewMessageColumn(
                    onOpenGoogleReview = onOpenGoogleReview,
                    modifier = Modifier.fillMaxWidth(),
                  )
                  QrCodeCard(url = config.googleReviewUrl)
                }
              }
            }
          }
        }
      }
    }

    // 5. RODAPÉ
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
private fun ReviewMessageColumn(
  onOpenGoogleReview: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(
    modifier = modifier,
    verticalArrangement = Arrangement.spacedBy(10.dp),
  ) {
    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
      repeat(5) {
        Icon(
          imageVector = Icons.Default.Star,
          contentDescription = null,
          tint = AntiqueGold,
          modifier = Modifier.size(20.dp),
        )
      }
    }
    Text(
      text = "Obrigado por escolher a Barber Shop Central!",
      style = MaterialTheme.typography.headlineMedium,
      color = AntiqueGold,
    )
    Text(
      text = "Sua avaliação ajuda mais clientes no Cabo de Santo Agostinho a conhecerem nosso trabalho. Escaneie o QR Code ou toque no botão abaixo.",
      style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
      color = InkOnDark,
    )
    Spacer(modifier = Modifier.height(4.dp))
    Button(
      onClick = onOpenGoogleReview,
      modifier = Modifier
        .fillMaxWidth()
        .minimumInteractiveComponentSize()
        .testTag("google_review_button"),
      colors = ButtonDefaults.buttonColors(
        containerColor = AntiqueGold,
        contentColor = EspressoDark,
      ),
      shape = RoundedCornerShape(6.dp),
    ) {
      Icon(
        imageVector = Icons.Default.Star,
        contentDescription = null,
        modifier = Modifier.size(18.dp),
      )
      Spacer(modifier = Modifier.width(8.dp))
      Text(
        text = "AVALIAR NO GOOGLE",
        style = MaterialTheme.typography.labelLarge,
      )
    }
  }
}
