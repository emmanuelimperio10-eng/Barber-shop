package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.shopDataStore: DataStore<Preferences> by preferencesDataStore(
  name = "barber_shop_central_config"
)

data class ShopConfig(
  val whatsappNumber: String = "",
  val weekdayHours: String = "Segunda a sexta-feira: 18h às 20h",
  val saturdayHours: String = "Sábado: horário editável pelo proprietário",
  val sundayHours: String = "Domingo: fechado (editável)",
  val durationNote: String = "Atendimento com duração aproximada de 30 minutos por cliente.",
  val timeSlotsCsv: String = "18:00, 18:30, 19:00, 19:30, 20:00",
  val address: String = "Cabo de Santo Agostinho, Pernambuco (edite o endereço completo)",
  val googleMapsUrl: String =
    "https://www.google.com/maps/search/?api=1&query=Cabo+de+Santo+Agostinho+PE",
  val googleReviewUrl: String =
    "https://www.google.com/search?q=Barber+Shop+Central+Cabo+de+Santo+Agostinho+PE",
  val instagramHandle: String = "@barbershopcentral",
  val minoxidilPrice: String = "Sob consulta",
  val escurecedorPrice: String = "Sob consulta",
) {
  val timeSlots: List<String>
    get() = timeSlotsCsv
      .split(",")
      .map { it.trim() }
      .filter { it.isNotEmpty() }
      .ifEmpty { listOf("18:00", "18:30", "19:00", "19:30", "20:00") }

  val sanitizedWhatsappDigits: String
    get() = whatsappNumber.filter { it.isDigit() }
}

class ShopPreferencesRepository(private val context: Context) {

  private object Keys {
    val WHATSAPP_NUMBER = stringPreferencesKey("whatsapp_number")
    val WEEKDAY_HOURS = stringPreferencesKey("weekday_hours")
    val SATURDAY_HOURS = stringPreferencesKey("saturday_hours")
    val SUNDAY_HOURS = stringPreferencesKey("sunday_hours")
    val DURATION_NOTE = stringPreferencesKey("duration_note")
    val TIME_SLOTS_CSV = stringPreferencesKey("time_slots_csv")
    val ADDRESS = stringPreferencesKey("address")
    val GOOGLE_MAPS_URL = stringPreferencesKey("google_maps_url")
    val GOOGLE_REVIEW_URL = stringPreferencesKey("google_review_url")
    val INSTAGRAM_HANDLE = stringPreferencesKey("instagram_handle")
    val MINOXIDIL_PRICE = stringPreferencesKey("minoxidil_price")
    val ESCURECEDOR_PRICE = stringPreferencesKey("escurecedor_price")
  }

  val configFlow: Flow<ShopConfig> = context.shopDataStore.data.map { prefs ->
    val defaults = ShopConfig()
    ShopConfig(
      whatsappNumber = prefs[Keys.WHATSAPP_NUMBER] ?: defaults.whatsappNumber,
      weekdayHours = prefs[Keys.WEEKDAY_HOURS] ?: defaults.weekdayHours,
      saturdayHours = prefs[Keys.SATURDAY_HOURS] ?: defaults.saturdayHours,
      sundayHours = prefs[Keys.SUNDAY_HOURS] ?: defaults.sundayHours,
      durationNote = prefs[Keys.DURATION_NOTE] ?: defaults.durationNote,
      timeSlotsCsv = prefs[Keys.TIME_SLOTS_CSV] ?: defaults.timeSlotsCsv,
      address = prefs[Keys.ADDRESS] ?: defaults.address,
      googleMapsUrl = prefs[Keys.GOOGLE_MAPS_URL] ?: defaults.googleMapsUrl,
      googleReviewUrl = prefs[Keys.GOOGLE_REVIEW_URL] ?: defaults.googleReviewUrl,
      instagramHandle = prefs[Keys.INSTAGRAM_HANDLE] ?: defaults.instagramHandle,
      minoxidilPrice = prefs[Keys.MINOXIDIL_PRICE] ?: defaults.minoxidilPrice,
      escurecedorPrice = prefs[Keys.ESCURECEDOR_PRICE] ?: defaults.escurecedorPrice,
    )
  }

  suspend fun saveConfig(config: ShopConfig) {
    context.shopDataStore.edit { prefs ->
      prefs[Keys.WHATSAPP_NUMBER] = config.whatsappNumber.trim()
      prefs[Keys.WEEKDAY_HOURS] = config.weekdayHours.trim().ifEmpty { "Segunda a sexta-feira: 18h às 20h" }
      prefs[Keys.SATURDAY_HOURS] = config.saturdayHours.trim()
      prefs[Keys.SUNDAY_HOURS] = config.sundayHours.trim()
      prefs[Keys.DURATION_NOTE] =
        config.durationNote.trim().ifEmpty { "Atendimento com duração aproximada de 30 minutos por cliente." }
      prefs[Keys.TIME_SLOTS_CSV] = config.timeSlotsCsv.trim()
      prefs[Keys.ADDRESS] = config.address.trim().ifEmpty { "Cabo de Santo Agostinho, Pernambuco" }
      prefs[Keys.GOOGLE_MAPS_URL] = config.googleMapsUrl.trim()
      prefs[Keys.GOOGLE_REVIEW_URL] = config.googleReviewUrl.trim()
      prefs[Keys.INSTAGRAM_HANDLE] = config.instagramHandle.trim()
      prefs[Keys.MINOXIDIL_PRICE] = config.minoxidilPrice.trim().ifEmpty { "Sob consulta" }
      prefs[Keys.ESCURECEDOR_PRICE] = config.escurecedorPrice.trim().ifEmpty { "Sob consulta" }
    }
  }
}
