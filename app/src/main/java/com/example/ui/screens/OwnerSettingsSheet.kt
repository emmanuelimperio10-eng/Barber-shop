package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.ShopConfig
import com.example.ui.components.VintageOrnamentDivider
import com.example.ui.theme.CoffeeBrown
import com.example.ui.theme.CreamPaper
import com.example.ui.theme.DarkOlive

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OwnerSettingsSheet(
  currentConfig: ShopConfig,
  onSave: (ShopConfig) -> Unit,
  onDismiss: () -> Unit,
) {
  val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
  var whatsapp by remember(currentConfig) { mutableStateOf(currentConfig.whatsappNumber) }
  var weekdayHours by remember(currentConfig) { mutableStateOf(currentConfig.weekdayHours) }
  var saturdayHours by remember(currentConfig) { mutableStateOf(currentConfig.saturdayHours) }
  var sundayHours by remember(currentConfig) { mutableStateOf(currentConfig.sundayHours) }
  var timeSlotsCsv by remember(currentConfig) { mutableStateOf(currentConfig.timeSlotsCsv) }
  var address by remember(currentConfig) { mutableStateOf(currentConfig.address) }
  var mapsUrl by remember(currentConfig) { mutableStateOf(currentConfig.googleMapsUrl) }
  var reviewUrl by remember(currentConfig) { mutableStateOf(currentConfig.googleReviewUrl) }
  var instagram by remember(currentConfig) { mutableStateOf(currentConfig.instagramHandle) }
  var minoxidilPrice by remember(currentConfig) { mutableStateOf(currentConfig.minoxidilPrice) }
  var escurecedorPrice by remember(currentConfig) { mutableStateOf(currentConfig.escurecedorPrice) }

  ModalBottomSheet(
    onDismissRequest = onDismiss,
    sheetState = sheetState,
    containerColor = MaterialTheme.colorScheme.surface,
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .verticalScroll(rememberScrollState())
        .padding(horizontal = 20.dp)
        .padding(bottom = 28.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Text(
        text = "PAINEL DO PROPRIETÁRIO",
        style = MaterialTheme.typography.headlineSmall,
        color = CoffeeBrown,
      )
      Text(
        text = "Configure o WhatsApp, horários, links do Google e preços dos produtos. As alterações ficam salvas no aparelho.",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
      VintageOrnamentDivider()

      OutlinedTextField(
        value = whatsapp,
        onValueChange = { whatsapp = it },
        label = { Text("WhatsApp com DDD (ex.: 81999999999)") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
        singleLine = true,
        modifier = Modifier
          .fillMaxWidth()
          .testTag("owner_whatsapp_input"),
      )

      OutlinedTextField(
        value = weekdayHours,
        onValueChange = { weekdayHours = it },
        label = { Text("Horário Segunda a Sexta") },
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
      )

      OutlinedTextField(
        value = saturdayHours,
        onValueChange = { saturdayHours = it },
        label = { Text("Horário Sábado") },
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
      )

      OutlinedTextField(
        value = sundayHours,
        onValueChange = { sundayHours = it },
        label = { Text("Horário Domingo") },
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
      )

      OutlinedTextField(
        value = timeSlotsCsv,
        onValueChange = { timeSlotsCsv = it },
        label = { Text("Horários para agendamento (separados por vírgula)") },
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
      )

      OutlinedTextField(
        value = address,
        onValueChange = { address = it },
        label = { Text("Endereço completo da barbearia") },
        modifier = Modifier.fillMaxWidth(),
      )

      OutlinedTextField(
        value = mapsUrl,
        onValueChange = { mapsUrl = it },
        label = { Text("Link do Google Maps") },
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
      )

      OutlinedTextField(
        value = reviewUrl,
        onValueChange = { reviewUrl = it },
        label = { Text("Link de Avaliação do Google (atualiza o QR Code)") },
        singleLine = true,
        modifier = Modifier
          .fillMaxWidth()
          .testTag("owner_review_url_input"),
      )

      OutlinedTextField(
        value = instagram,
        onValueChange = { instagram = it },
        label = { Text("Instagram (@usuario)") },
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
      )

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        OutlinedTextField(
          value = minoxidilPrice,
          onValueChange = { minoxidilPrice = it },
          label = { Text("Preço Don Pelo Minoxidil") },
          singleLine = true,
          modifier = Modifier.weight(1f),
        )
        OutlinedTextField(
          value = escurecedorPrice,
          onValueChange = { escurecedorPrice = it },
          label = { Text("Preço Don Pelo Escurecedor") },
          singleLine = true,
          modifier = Modifier.weight(1f),
        )
      }

      Spacer(modifier = Modifier.height(4.dp))

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        OutlinedButton(
          onClick = onDismiss,
          modifier = Modifier
            .weight(1f)
            .minimumInteractiveComponentSize()
            .testTag("owner_cancel_button"),
          shape = RoundedCornerShape(6.dp),
        ) {
          Text("Cancelar")
        }
        Button(
          onClick = {
            onSave(
              currentConfig.copy(
                whatsappNumber = whatsapp,
                weekdayHours = weekdayHours,
                saturdayHours = saturdayHours,
                sundayHours = sundayHours,
                timeSlotsCsv = timeSlotsCsv,
                address = address,
                googleMapsUrl = mapsUrl,
                googleReviewUrl = reviewUrl,
                instagramHandle = instagram,
                minoxidilPrice = minoxidilPrice,
                escurecedorPrice = escurecedorPrice,
              )
            )
          },
          modifier = Modifier
            .weight(1f)
            .minimumInteractiveComponentSize()
            .testTag("owner_save_button"),
          colors = ButtonDefaults.buttonColors(
            containerColor = DarkOlive,
            contentColor = CreamPaper,
          ),
          shape = RoundedCornerShape(6.dp),
        ) {
          Text("Salvar Tudo")
        }
      }
    }
  }
}
