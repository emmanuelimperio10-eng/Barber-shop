package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.ContentCut
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.ContentCut
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PhotoLibrary
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.BarberShopViewModel
import com.example.ui.BarberTab
import com.example.ui.components.PhotoLightboxDialog
import com.example.ui.screens.BookingAndLocationScreen
import com.example.ui.screens.GalleryScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.OwnerSettingsSheet
import com.example.ui.screens.ServicesAndProductsScreen
import com.example.ui.theme.AgedBronze
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.BarberShopCentralTheme
import com.example.ui.theme.CoffeeBrown
import com.example.ui.theme.EspressoDark
import com.example.ui.theme.InkMutedOnDark
import com.example.ui.theme.InkOnDark
import com.example.ui.utils.IntentActions
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

  private val viewModel: BarberShopViewModel by viewModels()

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      BarberShopCentralTheme {
        BarberShopApp(viewModel = viewModel)
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BarberShopApp(viewModel: BarberShopViewModel) {
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()
  val config by viewModel.shopConfig.collectAsStateWithLifecycle()
  val context = LocalContext.current
  val snackbarHostState = remember { SnackbarHostState() }
  val scope = rememberCoroutineScope()

  if (uiState.currentTab != BarberTab.HOME) {
    BackHandler {
      viewModel.selectTab(BarberTab.HOME)
    }
  }

  val showMissingWhatsAppSnackbar: () -> Unit = {
    scope.launch {
      val result = snackbarHostState.showSnackbar(
        message = "Mensagem copiada! Configure o número do WhatsApp nas configurações.",
        actionLabel = "Configurar",
        duration = SnackbarDuration.Long,
      )
      if (result == SnackbarResult.ActionPerformed) {
        viewModel.setOwnerSettingsVisible(true)
      }
    }
  }

  val showErrorSnackbar: (String) -> Unit = { errorMsg ->
    scope.launch {
      snackbarHostState.showSnackbar(errorMsg)
    }
  }

  val openGeneralWhatsApp: () -> Unit = {
    IntentActions.openWhatsApp(
      context = context,
      phoneDigits = config.sanitizedWhatsappDigits,
      message = "Olá Williton! Vim pelo app da Barber Shop Central e gostaria de mais informações.",
      onMissingNumber = showMissingWhatsAppSnackbar,
      onError = showErrorSnackbar,
    )
  }

  val openInstagram: () -> Unit = {
    IntentActions.openInstagram(
      context = context,
      handle = config.instagramHandle,
      onError = showErrorSnackbar,
    )
  }

  val openMaps: () -> Unit = {
    IntentActions.openExternalUrl(
      context = context,
      rawUrl = config.googleMapsUrl,
      onError = showErrorSnackbar,
    )
  }

  BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
    val useNavRail = maxWidth >= 680.dp

    Scaffold(
      modifier = Modifier.fillMaxSize(),
      contentWindowInsets = WindowInsets.safeDrawing,
      snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
      topBar = {
        CenterAlignedTopAppBar(
          colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = EspressoDark,
            titleContentColor = AntiqueGold,
            actionIconContentColor = AntiqueGold,
          ),
          title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Image(
                painter = painterResource(id = R.drawable.photo_logo_crest),
                contentDescription = "Logo Barber Shop Central",
                modifier = Modifier
                  .size(30.dp)
                  .clip(CircleShape)
                  .border(1.dp, AgedBronze, CircleShape),
                contentScale = ContentScale.Crop,
              )
              Spacer(modifier = Modifier.width(8.dp))
              Text(
                text = "BARBER SHOP CENTRAL",
                style = MaterialTheme.typography.titleSmall,
                color = AntiqueGold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
            }
          },
          actions = {
            IconButton(
              onClick = { viewModel.setOwnerSettingsVisible(true) },
              modifier = Modifier
                .minimumInteractiveComponentSize()
                .testTag("owner_settings_button"),
            ) {
              Icon(
                imageVector = Icons.Default.Settings,
                contentDescription = "Configurações do proprietário",
                tint = AntiqueGold,
              )
            }
          },
        )
      },
      bottomBar = {
        if (!useNavRail) {
          NavigationBar(
            containerColor = EspressoDark,
            contentColor = InkOnDark,
          ) {
            BarberTab.entries.forEach { tab ->
              val selected = uiState.currentTab == tab
              NavigationBarItem(
                selected = selected,
                onClick = { viewModel.selectTab(tab) },
                icon = {
                  Icon(
                    imageVector = tabIcon(tab, selected),
                    contentDescription = tab.label,
                  )
                },
                label = {
                  Text(
                    text = tab.label,
                    style = MaterialTheme.typography.labelSmall,
                    maxLines = 1,
                  )
                },
                colors = NavigationBarItemDefaults.colors(
                  selectedIconColor = EspressoDark,
                  selectedTextColor = AntiqueGold,
                  indicatorColor = AntiqueGold,
                  unselectedIconColor = InkMutedOnDark,
                  unselectedTextColor = InkMutedOnDark,
                ),
                modifier = Modifier.testTag("nav_tab_${tab.route}"),
              )
            }
          }
        }
      },
    ) { innerPadding ->
      Row(
        modifier = Modifier
          .fillMaxSize()
          .padding(innerPadding),
      ) {
        if (useNavRail) {
          NavigationRail(
            modifier = Modifier.fillMaxHeight(),
            containerColor = EspressoDark,
            contentColor = InkOnDark,
          ) {
            Spacer(modifier = Modifier.weight(0.2f))
            BarberTab.entries.forEach { tab ->
              val selected = uiState.currentTab == tab
              NavigationRailItem(
                selected = selected,
                onClick = { viewModel.selectTab(tab) },
                icon = {
                  Icon(
                    imageVector = tabIcon(tab, selected),
                    contentDescription = tab.label,
                  )
                },
                label = {
                  Text(
                    text = tab.label,
                    style = MaterialTheme.typography.labelSmall,
                  )
                },
                colors = NavigationRailItemDefaults.colors(
                  selectedIconColor = EspressoDark,
                  selectedTextColor = AntiqueGold,
                  indicatorColor = AntiqueGold,
                  unselectedIconColor = InkMutedOnDark,
                  unselectedTextColor = InkMutedOnDark,
                ),
                modifier = Modifier.testTag("rail_tab_${tab.route}"),
              )
            }
            Spacer(modifier = Modifier.weight(1f))
          }
        }

        Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
          Crossfade(
            targetState = uiState.currentTab,
            label = "tab_crossfade",
          ) { tab ->
            when (tab) {
              BarberTab.HOME -> HomeScreen(
                config = config,
                onNavigateTab = viewModel::selectTab,
                onOpenPhoto = viewModel::openLightbox,
                onOpenWhatsApp = openGeneralWhatsApp,
                onOpenInstagram = openInstagram,
                onOpenMaps = openMaps,
              )

              BarberTab.SERVICES -> ServicesAndProductsScreen(
                config = config,
                onBookService = viewModel::bookService,
                onInquireProduct = { product ->
                  IntentActions.openWhatsApp(
                    context = context,
                    phoneDigits = config.sanitizedWhatsappDigits,
                    message = viewModel.buildProductInquiryMessage(product.title),
                    onMissingNumber = showMissingWhatsAppSnackbar,
                    onError = showErrorSnackbar,
                  )
                },
                onOpenOwnerSettings = { viewModel.setOwnerSettingsVisible(true) },
                onNavigateTab = viewModel::selectTab,
                onOpenWhatsApp = openGeneralWhatsApp,
                onOpenInstagram = openInstagram,
                onOpenMaps = openMaps,
              )

              BarberTab.GALLERY -> GalleryScreen(
                config = config,
                selectedCategory = uiState.galleryFilter,
                onSelectCategory = viewModel::selectGalleryFilter,
                onOpenPhoto = viewModel::openLightbox,
                onNavigateTab = viewModel::selectTab,
                onOpenWhatsApp = openGeneralWhatsApp,
                onOpenInstagram = openInstagram,
                onOpenMaps = openMaps,
              )

              BarberTab.BOOKING -> BookingAndLocationScreen(
                uiState = uiState,
                config = config,
                messagePreview = viewModel.buildWhatsAppBookingMessage(),
                onSelectService = viewModel::updateSelectedService,
                onClientNameChange = viewModel::updateClientName,
                onSelectDay = viewModel::updateSelectedDay,
                onSelectTime = viewModel::updateSelectedTime,
                onNotesChange = viewModel::updateCustomNotes,
                onSubmitWhatsAppBooking = {
                  IntentActions.openWhatsApp(
                    context = context,
                    phoneDigits = config.sanitizedWhatsappDigits,
                    message = viewModel.buildWhatsAppBookingMessage(),
                    onMissingNumber = showMissingWhatsAppSnackbar,
                    onError = showErrorSnackbar,
                  )
                },
                onOpenOwnerSettings = { viewModel.setOwnerSettingsVisible(true) },
                onOpenMaps = openMaps,
                onOpenGoogleReview = {
                  IntentActions.openExternalUrl(
                    context = context,
                    rawUrl = config.googleReviewUrl,
                    onError = showErrorSnackbar,
                  )
                },
                onNavigateTab = viewModel::selectTab,
                onOpenWhatsApp = openGeneralWhatsApp,
                onOpenInstagram = openInstagram,
              )
            }
          }
        }
      }
    }
  }

  uiState.lightboxPhoto?.let { photo ->
    PhotoLightboxDialog(
      photo = photo,
      onDismiss = viewModel::closeLightbox,
    )
  }

  if (uiState.showOwnerSettings) {
    OwnerSettingsSheet(
      currentConfig = config,
      onSave = { updated ->
        viewModel.saveOwnerConfig(updated)
        scope.launch {
          snackbarHostState.showSnackbar("Configurações da Barber Shop Central salvas!")
        }
      },
      onDismiss = { viewModel.setOwnerSettingsVisible(false) },
    )
  }
}

private fun tabIcon(tab: BarberTab, selected: Boolean) = when (tab) {
  BarberTab.HOME -> if (selected) Icons.Filled.Home else Icons.Outlined.Home
  BarberTab.SERVICES -> if (selected) Icons.Filled.ContentCut else Icons.Outlined.ContentCut
  BarberTab.GALLERY -> if (selected) Icons.Filled.PhotoLibrary else Icons.Outlined.PhotoLibrary
  BarberTab.BOOKING -> if (selected) Icons.Filled.CalendarMonth else Icons.Outlined.CalendarMonth
}
