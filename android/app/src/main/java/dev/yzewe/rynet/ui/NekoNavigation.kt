package dev.yzewe.rynet.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
internal fun NekoBottomBar(
    screen: Screen,
    onHome: () -> Unit,
    onServers: () -> Unit,
    onGroups: () -> Unit,
    onSettings: () -> Unit
) {
    val items = listOf(
        Triple("⌂", "Главная", Screen.Home to onHome),
        Triple("◈", "Серверы", Screen.Servers to onServers),
        Triple("⟲", "Группы", Screen.Groups to onGroups),
        Triple("⚙", "Настройки", Screen.Settings to onSettings)
    )
    Surface(color = MaterialTheme.colorScheme.surface, tonalElevation = 5.dp) {
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 7.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEach { (symbol, label, action) ->
                val selected = screen == action.first || (label == "Настройки" && screen == Screen.Settings)
                Column(
                    Modifier.weight(1f).clip(RoundedCornerShape(16.dp)).clickable { action.second() }.padding(vertical = 5.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(symbol, color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.titleLarge)
                    Text(label, color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.labelSmall, fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium)
                }
            }
        }
    }
}

@Composable
internal fun NekoGroupsScreen(
    automatic: Boolean,
    chosenName: String?,
    onEnableAuto: () -> Unit,
    onDisableAuto: () -> Unit,
    onDetails: () -> Unit,
    onServers: () -> Unit
) {
    Column(
        Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text("Группы", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
        Text("Управление выбором подключения", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Surface(color = MaterialTheme.colorScheme.surfaceContainer, shape = RoundedCornerShape(24.dp)) {
            Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("АВТОВЫБОР", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                Text(if (automatic) "Автоматический режим включён" else "Ручной выбор сервера", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onSurface, fontWeight = FontWeight.SemiBold)
                Text(chosenName?.let { "Текущий сервер: $it" } ?: "Сервер пока не выбран", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Surface(color = MaterialTheme.colorScheme.primary, shape = RoundedCornerShape(14.dp), modifier = Modifier.clickable { if (automatic) onDisableAuto() else onEnableAuto() }) {
                        Text(if (automatic) "Выключить авто" else "Включить авто", Modifier.padding(horizontal = 15.dp, vertical = 11.dp), color = MaterialTheme.colorScheme.onPrimary, fontWeight = FontWeight.SemiBold)
                    }
                    Surface(color = MaterialTheme.colorScheme.surfaceVariant, shape = RoundedCornerShape(14.dp), modifier = Modifier.clickable(onClick = onDetails)) {
                        Text("Подробнее", Modifier.padding(horizontal = 15.dp, vertical = 11.dp), color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
        Surface(color = MaterialTheme.colorScheme.surfaceContainerLow, shape = RoundedCornerShape(20.dp)) {
            Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                Text("Прокси-группы Clash", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface, fontWeight = FontWeight.SemiBold)
                Text("Типы Select, URL-Test и Fallback пока не реализованы в сетевом ядре. Здесь показан только реально работающий автовыбор ryNet — фиктивных переключателей нет.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("Открыть список серверов →", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold, modifier = Modifier.clickable(onClick = onServers).padding(top = 5.dp))
            }
        }
    }
}
