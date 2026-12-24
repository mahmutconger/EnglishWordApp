package com.anlarsinsoftware.englishwordsapp.Util

import android.content.Intent
import com.anlarsinsoftware.englishwordsapp.BuildConfig

// Anahtar local.properties dosyasından okunur; depoya eklenmez.
val OPEN_ROUTER_API_KEY: String = BuildConfig.OPEN_ROUTER_API_KEY

val email_intent = Intent(Intent.ACTION_SEND).apply {
    type = "message/rfc822"
    putExtra(Intent.EXTRA_EMAIL, arrayOf("penlinguapp@gmail.com"))
    putExtra(Intent.EXTRA_SUBJECT, "Geri Bildirim")
    putExtra(Intent.EXTRA_TEXT, "Uygulama hakkında geri bildiriminizi buraya yazabilirsiniz.")
}
