package com.example.ui.components

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast

fun launchPhoneDialer(context: Context, phoneNumber: String) {
  val sanitized = phoneNumber.trim()
  if (sanitized.isEmpty()) return
  val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$sanitized"))
  try {
    context.startActivity(intent)
  } catch (_: Throwable) {
    Toast.makeText(context, "Dial: $sanitized", Toast.LENGTH_SHORT).show()
  }
}

fun launchMapsSearch(context: Context, rawAddress: String) {
  val cleanAddress = rawAddress.substringBefore("(").trim()
  val uri =
    Uri.parse("https://www.google.com/maps/search/?api=1&query=${Uri.encode(cleanAddress)}")
  val intent = Intent(Intent.ACTION_VIEW, uri)
  try {
    context.startActivity(intent)
  } catch (_: Throwable) {
    Toast.makeText(context, cleanAddress, Toast.LENGTH_SHORT).show()
  }
}
