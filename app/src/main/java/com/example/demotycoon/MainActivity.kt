package com.example.demotycoon

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.demotycoon.ui.theme.DemoTycoonTheme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DemoTycoonTheme(darkTheme = false) {
                TycoonScreen()
            }
        }
    }
}

@Composable
private fun TycoonScreen() {
    val money = rememberSaveable { mutableStateOf(0L) }
    val tapValue = rememberSaveable { mutableStateOf(1L) }
    val autoIncome = rememberSaveable { mutableStateOf(0L) }

    val upgrades = remember { mutableStateOf(defaultUpgrades()) }

    LaunchedEffect(autoIncome.value) {
        while (true) {
            delay(1000)
            if (autoIncome.value > 0) {
                money.value += autoIncome.value
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "Kasa: ${money.value}₺",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
        )
        Text(
            text = "Saniyede +${autoIncome.value}₺ | Tıklama +${tapValue.value}₺",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { money.value += tapValue.value },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(text = stringResource(id = R.string.tap_to_earn), fontSize = 18.sp)
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = stringResource(id = R.string.upgrade_title),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
        )

        Spacer(modifier = Modifier.height(12.dp))

        upgrades.value.forEachIndexed { index, upgrade ->
            UpgradeCard(
                upgrade = upgrade,
                onBuy = {
                    val cost = upgrade.cost
                    if (money.value >= cost) {
                        money.value -= cost
                        when (upgrade.type) {
                            UpgradeType.TAP -> tapValue.value += upgrade.effect
                            UpgradeType.AUTO -> autoIncome.value += upgrade.effect
                        }
                        upgrades.value = upgrades.value.toMutableList().also {
                            it[index] = upgrade.copy(cost = (cost * 1.6).toLong())
                        }
                    }
                },
            )
            Spacer(modifier = Modifier.height(12.dp))
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = stringResource(id = R.string.automation_title),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "İpucu: Otomasyonu arttırmak için üretim yükseltmelerini satın al.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun UpgradeCard(
    upgrade: Upgrade,
    onBuy: () -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = upgrade.title, fontWeight = FontWeight.SemiBold)
                Text(
                    text = upgrade.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Button(onClick = onBuy) {
                Text(text = "${upgrade.cost}₺")
            }
        }
    }
}

private fun defaultUpgrades(): List<Upgrade> = listOf(
    Upgrade(
        title = "Limonata Standı",
        description = "Tıklama kazancını +1₺ artırır.",
        type = UpgradeType.TAP,
        effect = 1L,
        cost = 15L,
    ),
    Upgrade(
        title = "Soğuk Zincir",
        description = "Tıklama kazancını +3₺ artırır.",
        type = UpgradeType.TAP,
        effect = 3L,
        cost = 60L,
    ),
    Upgrade(
        title = "Otomatik Kasa",
        description = "Saniyede +2₺ kazandırır.",
        type = UpgradeType.AUTO,
        effect = 2L,
        cost = 120L,
    ),
    Upgrade(
        title = "Dağıtım Ekibi",
        description = "Saniyede +6₺ kazandırır.",
        type = UpgradeType.AUTO,
        effect = 6L,
        cost = 360L,
    ),
)

private data class Upgrade(
    val title: String,
    val description: String,
    val type: UpgradeType,
    val effect: Long,
    val cost: Long,
)

private enum class UpgradeType {
    TAP,
    AUTO,
}
