package com.msk.produtosperigosos.util

import android.os.Build
import android.text.Html
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.fromHtml

@Composable
fun htmlStringResource(id: Int): AnnotatedString {
    val string = stringResource(id)
    return remember(string) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            AnnotatedString.fromHtml(string)
        } else {
            // Fallback for older versions if necessary
            AnnotatedString(Html.fromHtml(string, Html.FROM_HTML_MODE_LEGACY).toString())
        }
    }
}
