package com.example.cryptotracker.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.cryptotracker.domain.model.Crypto
import java.text.NumberFormat
import java.util.Locale

@Composable
fun CryptoListItem(
    crypto: Crypto,
    modifier: Modifier = Modifier
) {
    val currencyFormat = NumberFormat.getCurrencyInstance(Locale.US)
    val percentFormat = NumberFormat.getPercentInstance(Locale.US).apply {
        minimumFractionDigits = 2
        maximumFractionDigits = 2
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Left side: Icon + Symbol + Name
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            ) {
                // Crypto Icon
                AsyncImage(
                    model = crypto.image,
                    contentDescription = "${crypto.name} icon",
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.width(12.dp))

                // Symbol and Name
                Column {
                    Text(
                        text = crypto.symbol,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = crypto.name,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            // Right side: Price + Change
            Column(
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = currencyFormat.format(crypto.currentPrice),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(4.dp))

                val changePercent = crypto.priceChangePercentage24h / 100
                val changeText = if (changePercent >= 0) {
                    "+${percentFormat.format(changePercent)}"
                } else {
                    percentFormat.format(changePercent)
                }

                Text(
                    text = changeText,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (changePercent >= 0) Color(0xFF4CAF50) else Color(0xFFF44336)
                )
            }
        }

        // Market Cap Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 68.dp, end = 16.dp, bottom = 16.dp)
        ) {
            Text(
                text = "Market Cap: ${formatMarketCap(crypto.marketCap)}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

private fun formatMarketCap(marketCap: Long): String {
    return when {
        marketCap >= 1_000_000_000_000 ->
            "${String.format("%.2f", marketCap / 1_000_000_000_000.0)}T"
        marketCap >= 1_000_000_000 ->
            "${String.format("%.2f", marketCap / 1_000_000_000.0)}B"
        marketCap >= 1_000_000 ->
            "${String.format("%.2f", marketCap / 1_000_000.0)}M"
        else -> "${marketCap}"
    }
}