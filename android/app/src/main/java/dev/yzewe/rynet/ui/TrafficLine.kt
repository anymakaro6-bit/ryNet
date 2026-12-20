package dev.yzewe.rynet.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalResources
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import dev.yzewe.rynet.Lang
import dev.yzewe.rynet.data.CoreStats
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

/**
 * Счётчик трафика за текущее подключение: отдельно то, что идёт через VPN,
 * и то, что идёт напрямую (по правилам маршрутизации мимо VPN).
 */
@Composable
internal fun TrafficLine(color: Color, modifier: Modifier = Modifier) {
    val ctx = LocalContext.current
    val res = LocalResources.current
    val lifecycle = LocalLifecycleOwner.current.lifecycle
    val snap by produceState<CoreStats.Snapshot?>(null) {
        val stats = withContext(Dispatchers.IO) { CoreStats.open(ctx) }
        lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            while (true) {
                value = withContext(Dispatchers.IO) { stats?.read() }
                delay(2000)
            }
        }
    }
    val s = snap ?: return
    val ru = Lang.locale.language == "ru"
    val style = MaterialTheme.typography.bodySmall.copy(fontFeatureSettings = "tnum")
    Column(modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            (if (ru) "Через VPN" else "Via VPN") + "  ↓ ${bytes(res, s.vpnDown)}  ↑ ${bytes(res, s.vpnUp)}",
            style = style,
            color = color,
            textAlign = TextAlign.Center,
            maxLines = 1
        )
        Text(
            (if (ru) "Напрямую" else "Direct") + "  ↓ ${bytes(res, s.directDown)}  ↑ ${bytes(res, s.directUp)}",
            style = style,
            color = color,
            textAlign = TextAlign.Center,
            maxLines = 1
        )
    }
}
