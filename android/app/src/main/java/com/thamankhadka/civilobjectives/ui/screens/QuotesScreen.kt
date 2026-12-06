package com.thamankhadka.civilobjectives.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ChevronLeft
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.FormatQuote
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.thamankhadka.civilobjectives.data.QuotesRepository
import com.thamankhadka.civilobjectives.ui.theme.BluePrimary
import com.thamankhadka.civilobjectives.ui.theme.BlueSurfaceTint
import com.thamankhadka.civilobjectives.ui.theme.SlateMuted
import com.thamankhadka.civilobjectives.ui.theme.SlateOutline
import com.thamankhadka.civilobjectives.ui.theme.SlateText

@Composable
fun QuotesScreen(
    activeQuoteIndex: Int,
    onPrevQuote: () -> Unit,
    onNextQuote: () -> Unit,
    onRandomQuote: () -> Unit,
    onSelectQuote: (Int) -> Unit
) {
    val activeQuote = QuotesRepository.quotes[activeQuoteIndex]

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column {
                Text(
                    text = "15 Civil Engineering Quotes",
                    style = MaterialTheme.typography.headlineMedium,
                    color = SlateText
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Curated wisdom from structural pioneers, concrete scholars, and builders.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = SlateMuted
                )
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, BluePrimary.copy(alpha = 0.45f))
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(BlueSurfaceTint),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.FormatQuote,
                                    contentDescription = null,
                                    tint = BluePrimary
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = "Quote ${activeQuoteIndex + 1} of ${QuotesRepository.quotes.size}",
                                style = MaterialTheme.typography.labelMedium,
                                color = SlateMuted
                            )
                        }
                        Row {
                            IconButton(onClick = onPrevQuote) {
                                Icon(Icons.Rounded.ChevronLeft, contentDescription = "Previous", tint = BluePrimary)
                            }
                            IconButton(onClick = onNextQuote) {
                                Icon(Icons.Rounded.ChevronRight, contentDescription = "Next", tint = BluePrimary)
                            }
                        }
                    }

                    HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = SlateOutline)

                    Text(
                        text = "“${activeQuote.text}”",
                        style = MaterialTheme.typography.titleMedium,
                        color = SlateText
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "${activeQuote.author} · ${activeQuote.role}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = BluePrimary,
                        fontWeight = FontWeight.Medium
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedButton(
                        onClick = onRandomQuote,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, SlateOutline)
                    ) {
                        Icon(Icons.Rounded.Shuffle, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Inspire Me")
                    }
                }
            }
        }

        items(QuotesRepository.quotes.indices.toList()) { idx ->
            val quote = QuotesRepository.quotes[idx]
            val selected = idx == activeQuoteIndex
            Card(
                onClick = { onSelectQuote(idx) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (selected) BlueSurfaceTint else Color.White
                ),
                border = BorderStroke(
                    1.dp,
                    if (selected) BluePrimary else SlateOutline
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = String.format("%02d.", quote.id),
                        style = MaterialTheme.typography.labelMedium,
                        color = BluePrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "“${quote.text}”",
                        style = MaterialTheme.typography.bodyLarge,
                        color = SlateText
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "${quote.author} · ${quote.role}",
                        style = MaterialTheme.typography.labelMedium,
                        color = SlateMuted
                    )
                }
            }
        }
    }
}
