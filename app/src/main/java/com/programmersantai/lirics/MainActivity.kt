package com.programmersantai.lirics

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.programmersantai.lirics.ui.theme.LiricsTheme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LiricsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LyricScreenWithStanzas(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

// =========================================================================
// DelayedMultiStanzaLyrics - for Per-Letter Display
// =========================================================================

@Composable
fun DelayedMultiStanzaLyrics(
    fullLyrics: String,
    letterDelayMillis: Long = 70L,
    stanzaDelayMillis: Long = 1500L,
    modifier: Modifier = Modifier
) {
    val stanzas = remember(fullLyrics) { fullLyrics.trimIndent().split("\n") }

    var currentDisplayedText by remember { mutableStateOf("") }

    LaunchedEffect(key1 = stanzas) {
        currentDisplayedText = ""

        stanzas.forEachIndexed { index, stanza ->

            stanza.forEach { char ->
                currentDisplayedText += char

                delay(letterDelayMillis)
            }

            if (index < stanzas.lastIndex) {
                currentDisplayedText += "\n"

                delay(stanzaDelayMillis)
            }
        }
    }

    Text(
        text = currentDisplayedText,
        modifier = modifier
    )
}


@Composable
fun LyricScreenWithStanzas(modifier: Modifier = Modifier) {
    val multiStanzaLyrics = """
        Sekarang kamu sama yang lain

        Awalnya ku cuma cobain
        Tapi ku ketagihan
        Ku BiLang, "Amin", sampai ke pelaminan
    """.trimIndent()

    Column(modifier = modifier.fillMaxWidth().padding(24.dp)) {


        DelayedMultiStanzaLyrics(
            fullLyrics = multiStanzaLyrics,
            letterDelayMillis = 60L,
            stanzaDelayMillis = 1500L
        )
    }
}
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LiricsTheme {
    }
}
