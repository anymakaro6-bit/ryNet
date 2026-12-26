package ru.gersio.r18650i

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale

private val Background = Color(0xFF100D18)
private val Panel = Color(0xFF1D1729)
private val Purple = Color(0xFF9B6DFF)
private val PurpleLight = Color(0xFFC7AEFF)
private val Muted = Color(0xFFB8ADC9)
private val Green = Color(0xFF72D6A0)
private val Red = Color(0xFFFF7777)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(
                primary = Purple,
                secondary = PurpleLight,
                background = Background,
                surface = Panel,
                onBackground = Color.White,
                onSurface = Color.White
            )) {
                R18650iScreen()
            }
        }
    }
}

private data class Measurement(
    val drop: Double,
    val current: Double,
    val resistance: Double
)

@Composable
private fun R18650iScreen() {
    var u1 by remember { mutableStateOf("3,81") }
    var u2 by remember { mutableStateOf("3,74") }
    var rh by remember { mutableStateOf("3,9") }
    var result by remember { mutableStateOf<Measurement?>(null) }
    var error by remember { mutableStateOf<String?>(null) }
    var showAbout by remember { mutableStateOf(false) }

    fun calculate() {
        val first = u1.toNumber()
        val second = u2.toNumber()
        val load = rh.toNumber()

        if (first == null || second == null || load == null) {
            error = "Заполните все поля корректными числами."
            result = null
            return
        }
        if (first <= 0.0 || second <= 0.0 || load <= 0.0) {
            error = "Все значения должны быть больше нуля."
            result = null
            return
        }
        if (first <= second) {
            error = "Первое напряжение должно быть больше второго."
            result = null
            return
        }

        val drop = first - second
        val current = second / load
        val resistance = drop / current
        if (!resistance.isFinite() || current <= 0.0) {
            error = "Не удалось выполнить расчёт. Проверьте значения."
            result = null
            return
        }
        result = Measurement(drop, current, resistance)
        error = null
    }

    Surface(modifier = Modifier.fillMaxSize(), color = Background) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text("R18650i", color = Color.White, fontSize = 29.sp, fontWeight = FontWeight.Bold)
                    Text("Расчёт внутреннего сопротивления", color = Muted, fontSize = 13.sp)
                }
                Text("●", color = Green, fontSize = 18.sp)
            }

            Card(
                colors = CardDefaults.cardColors(containerColor = Panel),
                shape = RoundedCornerShape(22.dp)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text("ДАННЫЕ ИЗМЕРЕНИЯ", color = PurpleLight, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    NumberField("Первое напряжение U1", "В", u1, { u1 = it; result = null; error = null })
                    NumberField("Второе напряжение U2", "В", u2, { u2 = it; result = null; error = null })
                    NumberField("Сопротивление нагрузки Rh", "Ом", rh, { rh = it; result = null; error = null })

                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(
                            onClick = { calculate() },
                            modifier = Modifier.weight(1f).height(52.dp),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Purple)
                        ) {
                            Text("Рассчитать", fontWeight = FontWeight.Bold)
                        }
                        Button(
                            onClick = {
                                u1 = ""; u2 = ""; rh = ""
                                result = null; error = null
                            },
                            modifier = Modifier.height(52.dp),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF352A48))
                        ) {
                            Text("Очистить")
                        }
                    }
                }
            }

            if (error != null) {
                Text(error!!, color = Red, fontSize = 14.sp, modifier = Modifier.padding(horizontal = 4.dp))
            }

            Card(
                colors = CardDefaults.cardColors(containerColor = Panel),
                shape = RoundedCornerShape(22.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text("ПРОМЕЖУТОЧНЫЕ РЕЗУЛЬТАТЫ", color = PurpleLight, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    ResultLine("Падение напряжения", result?.let { format(it.drop) + " В" } ?: "—")
                    ResultLine("Ток через аккумулятор", result?.let { format(it.current) + " А" } ?: "—")
                }
            }

            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFF2A1D3D)),
                shape = RoundedCornerShape(22.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("РЕЗУЛЬТАТ ВЫЧИСЛЕНИЙ", color = PurpleLight, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    Text(
                        result?.let { "${format(it.resistance)} Ом" } ?: "— Ом",
                        color = Color.White,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        result?.let { "${format(it.resistance * 1000.0)} мОм" } ?: "— мОм",
                        color = Green,
                        fontSize = 23.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Button(
                onClick = { showAbout = !showAbout },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(if (showAbout) "Скрыть информацию" else "О программе", color = Muted)
            }
            if (showAbout) {
                Text(
                    "R18650i • версия 1.0.0\nКалькулятор внутреннего сопротивления аккумуляторов.\nРасчёт выполняется по введённым вручную значениям.",
                    color = Muted,
                    fontSize = 13.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Spacer(Modifier.height(8.dp))
            Text("Проверяйте измерения и соблюдайте правила безопасности при работе с аккумуляторами.", color = Muted, fontSize = 11.sp, textAlign = TextAlign.Center)
        }
    }
}

@Composable
private fun NumberField(label: String, unit: String, value: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        label = { Text(label) },
        suffix = { Text(unit, color = Muted) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        shape = RoundedCornerShape(14.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Purple,
            unfocusedBorderColor = Color(0xFF514463),
            focusedLabelColor = PurpleLight,
            unfocusedLabelColor = Muted,
            cursorColor = PurpleLight,
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White
        )
    )
}

@Composable
private fun ResultLine(title: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title, color = Muted, fontSize = 14.sp, modifier = Modifier.weight(1f))
        Text(value, color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
    }
}

private fun String.toNumber(): Double? =
    trim().replace(',', '.').takeIf { it.isNotEmpty() }?.toDoubleOrNull()

private fun format(value: Double): String =
    String.format(Locale("ru", "RU"), "%.3f", value)
