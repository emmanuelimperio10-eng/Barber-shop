package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.BarberCatalog
import com.example.data.BarberService
import com.example.data.GalleryCategory
import com.example.data.GalleryPhoto
import com.example.data.ShopConfig
import com.example.data.ShopPreferencesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class BarberTab(val route: String, val label: String) {
  HOME("home", "Início"),
  SERVICES("services", "Serviços"),
  GALLERY("gallery", "Galeria"),
  BOOKING("booking", "Agendar"),
}

data class BarberUiState(
  val currentTab: BarberTab = BarberTab.HOME,
  val selectedService: BarberService = BarberCatalog.services.first(),
  val clientName: String = "",
  val selectedDay: String = "Segunda-feira",
  val selectedTime: String = "18:00",
  val customNotes: String = "",
  val galleryFilter: GalleryCategory = GalleryCategory.ALL,
  val lightboxPhoto: GalleryPhoto? = null,
  val showOwnerSettings: Boolean = false,
)

class BarberShopViewModel(application: Application) : AndroidViewModel(application) {

  private val repository = ShopPreferencesRepository(application.applicationContext)

  val shopConfig: StateFlow<ShopConfig> = repository.configFlow.stateIn(
    scope = viewModelScope,
    started = SharingStarted.WhileSubscribed(5_000),
    initialValue = ShopConfig(),
  )

  private val _uiState = MutableStateFlow(BarberUiState())
  val uiState: StateFlow<BarberUiState> = _uiState.asStateFlow()

  fun selectTab(tab: BarberTab) {
    _uiState.update { it.copy(currentTab = tab) }
  }

  fun bookService(service: BarberService) {
    _uiState.update {
      it.copy(
        selectedService = service,
        currentTab = BarberTab.BOOKING,
      )
    }
  }

  fun updateSelectedService(service: BarberService) {
    _uiState.update { it.copy(selectedService = service) }
  }

  fun updateClientName(name: String) {
    _uiState.update { it.copy(clientName = name) }
  }

  fun updateSelectedDay(day: String) {
    _uiState.update { it.copy(selectedDay = day) }
  }

  fun updateSelectedTime(time: String) {
    _uiState.update { it.copy(selectedTime = time) }
  }

  fun updateCustomNotes(notes: String) {
    _uiState.update { it.copy(customNotes = notes) }
  }

  fun selectGalleryFilter(category: GalleryCategory) {
    _uiState.update { it.copy(galleryFilter = category) }
  }

  fun openLightbox(photo: GalleryPhoto) {
    _uiState.update { it.copy(lightboxPhoto = photo) }
  }

  fun closeLightbox() {
    _uiState.update { it.copy(lightboxPhoto = null) }
  }

  fun setOwnerSettingsVisible(visible: Boolean) {
    _uiState.update { it.copy(showOwnerSettings = visible) }
  }

  fun saveOwnerConfig(updated: ShopConfig) {
    viewModelScope.launch {
      repository.saveConfig(updated)
      _uiState.update {
        val validSlot = if (it.selectedTime in updated.timeSlots) {
          it.selectedTime
        } else {
          updated.timeSlots.first()
        }
        it.copy(
          showOwnerSettings = false,
          selectedTime = validSlot,
        )
      }
    }
  }

  fun buildWhatsAppBookingMessage(): String {
    val state = _uiState.value
    val name = state.clientName.trim().ifEmpty { "Cliente" }
    val notesLine = if (state.customNotes.isNotBlank()) {
      "\nObservação: ${state.customNotes.trim()}"
    } else {
      ""
    }
    return buildString {
      append("Olá Williton! Gostaria de solicitar um agendamento na *Barber Shop Central*.")
      append("\n\n• *Nome:* $name")
      append("\n• *Serviço:* ${state.selectedService.name} (${state.selectedService.priceLabel})")
      append("\n• *Dia:* ${state.selectedDay}")
      append("\n• *Horário desejado:* ${state.selectedTime}")
      append(notesLine)
      append("\n\nAguardo confirmação!")
    }
  }

  fun buildProductInquiryMessage(productName: String): String {
    return "Olá Williton! Vi o produto *$productName* no catálogo da Barber Shop Central e gostaria de consultar a disponibilidade."
  }
}
