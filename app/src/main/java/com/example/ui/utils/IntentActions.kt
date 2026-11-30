package com.example.ui.utils

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import java.net.URLEncoder

object IntentActions {

  fun openWhatsApp(
    context: Context,
    phoneDigits: String,
    message: String,
    onMissingNumber: () -> Unit,
    onError: (String) -> Unit,
  ) {
    if (phoneDigits.length < 8) {
      copyToClipboard(context, "Mensagem Barber Shop Central", message)
      onMissingNumber()
      return
    }
    val normalized = if (phoneDigits.startsWith("55")) phoneDigits else "55$phoneDigits"
    val encoded = URLEncoder.encode(message, "UTF-8")
    val url = "https://wa.me/$normalized?text=$encoded"
    openExternalUrl(context, url, onError)
  }

  fun openInstagram(
    context: Context,
    handle: String,
    onError: (String) -> Unit,
  ) {
    val cleanHandle = handle.trim().removePrefix("@").ifEmpty { "barbershopcentral" }
    openExternalUrl(context, "https://www.instagram.com/$cleanHandle/", onError)
  }

  fun openExternalUrl(
    context: Context,
    rawUrl: String,
    onError: (String) -> Unit,
  ) {
    val normalized = if (rawUrl.startsWith("http://") || rawUrl.startsWith("https://") || rawUrl.startsWith("geo:")) {
      rawUrl
    } else {
      "https://$rawUrl"
    }
    try {
      val intent = Intent(Intent.ACTION_VIEW, Uri.parse(normalized)).apply {
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
      }
      context.startActivity(intent)
    } catch (_: Exception) {
      onError("Não foi possível abrir o link neste aparelho.")
    }
  }

  fun copyToClipboard(context: Context, label: String, text: String) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
    clipboard?.setPrimaryClip(ClipData.newPlainText(label, text))
  }
}
