package com.example.currencyexchange.presentation

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForwardIos
import androidx.compose.material.icons.automirrored.rounded.Backspace
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.currencyexchange.presentation.theme.CurrencyExchangeTheme


@Composable
fun RatesScreen(
    rates: List<RateUi>,
    base: String = "USD"
) {

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        HeaderSection(base)

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            items(rates) { rate ->
                RateCard(rate)
            }
        }
    }
}

@Composable
private fun HeaderSection(base: String) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
    ) {

        Box(
            modifier = Modifier
                .fillMaxSize()
                .offset(200.dp, (-40).dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.tertiary.copy(.1f))
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .offset((-280).dp, 150.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.inversePrimary.copy(.3f))
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Exchange Rates",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Base: $base",
                fontFamily = FontFamily.Monospace,
                fontSize = 24.sp,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun RateCard(rate: RateUi) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(18.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {

        Column {
            Text(
                rate.code,
                fontFamily = FontFamily.Monospace,
                fontSize = 22.sp
            )

            Text(
                rate.name,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Text(
            rate.value,
            fontFamily = FontFamily.Monospace,
            fontSize = 22.sp,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

@Preview
@Composable
fun preview() {
    RatesScreen(
        rates = listOf(
            RateUi("USD", "US Dollar", "1.00"),
            RateUi("EUR", "Euro", "0.93"),
            RateUi("CNY", "Chinese Yuan", "7.21"),
            RateUi("RUB", "Russian Ruble", "92.3"),
            RateUi("GBP", "British Pound", "0.79"),
            RateUi("JPY", "Japanese Yen", "150.2")
        )
    )
}
