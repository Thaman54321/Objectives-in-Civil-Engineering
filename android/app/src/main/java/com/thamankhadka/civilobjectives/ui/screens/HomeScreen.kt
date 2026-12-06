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
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.ChevronLeft
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.FormatQuote
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.thamankhadka.civilobjectives.data.ConcreteQuestionsRepository
import com.thamankhadka.civilobjectives.data.QuotesRepository
import com.thamankhadka.civilobjectives.data.SubjectsRepository
import com.thamankhadka.civilobjectives.model.CivilSubject
import com.thamankhadka.civilobjectives.ui.theme.BlueDeep
import com.thamankhadka.civilobjectives.ui.theme.BluePrimary
import com.thamankhadka.civilobjectives.ui.theme.BlueSecondary
import com.thamankhadka.civilobjectives.ui.theme.BlueSurfaceTint
import com.thamankhadka.civilobjectives.ui.theme.SlateMuted
import com.thamankhadka.civilobjectives.ui.theme.SlateOutline
import com.thamankhadka.civilobjectives.ui.theme.SlateText

@Composable
fun HomeScreen(
    activeQuoteIndex: Int,
    onPrevQuote: () -> Unit,
    onNextQuote: () -> Unit,
    onRandomQuote: () -> Unit,
    onStartConcreteTest: () -> Unit,
    onOpenSubjects: () -> Unit,
    onOpenQuotes: () -> Unit,
    onSelectSubject: (CivilSubject) -> Unit
) {
    val quote = QuotesRepository.quotes[activeQuoteIndex]

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Hero Banner
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(BlueDeep, BluePrimary, BlueSecondary)
                        )
                    )
                    .padding(24.dp)
            ) {
                Column {
                    Text(
                        text = "Objectives in Civil Engineering App",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color(0xFFBFDBFE)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "App Developed by: Thaman Bahadur Khadka",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Inspiring Civil Engineers to Master Objective Fundamentals",
                        style = MaterialTheme.typography.headlineLarge,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Practice shuffled 10-question mock tests and review verified answers for every missed question.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFFDBEAFE)
                    )
                    Spacer(modifier = Modifier.height(18.dp))
                    Button(
                        onClick = onStartConcreteTest,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White,
                            contentColor = BlueDeep
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Shuffle,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Start Concrete Mock Test (10 Qs)",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // Quick Stats Grid
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    label = "Concrete Bank",
                    value = "${ConcreteQuestionsRepository.allQuestions.size} MCQs",
                    modifier = Modifier.weight(1f),
                    highlight = true
                )
                StatCard(
                    label = "Mock Test",
                    value = "10 Shuffled",
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Inspirational Quote Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, SlateOutline)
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
                                    .size(38.dp)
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
                            Column {
                                Text(
                                    text = "Engineering Inspiration",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = SlateText
                                )
                                Text(
                                    text = "Quote ${activeQuoteIndex + 1} of ${QuotesRepository.quotes.size}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = SlateMuted
                                )
                            }
                        }

                        Row {
                            IconButton(onClick = onPrevQuote) {
                                Icon(
                                    imageVector = Icons.Rounded.ChevronLeft,
                                    contentDescription = "Previous quote",
                                    tint = BluePrimary
                                )
                            }
                            IconButton(onClick = onNextQuote) {
                                Icon(
                                    imageVector = Icons.Rounded.ChevronRight,
                                    contentDescription = "Next quote",
                                    tint = BluePrimary
                                )
                            }
                        }
                    }

                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 14.dp),
                        color = SlateOutline
                    )

                    Text(
                        text = "“${quote.text}”",
                        style = MaterialTheme.typography.titleMedium,
                        color = SlateText
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "${quote.author} · ${quote.role}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = BluePrimary,
                        fontWeight = FontWeight.Medium
                    )

                    Spacer(modifier = Modifier.height(14.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(
                            onClick = onRandomQuote,
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, SlateOutline)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Shuffle,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Inspire Me")
                        }

                        TextButton(onClick = onOpenQuotes) {
                            Text("Read All 15 Quotes", color = BluePrimary)
                        }
                    }
                }
            }
        }

        // Subjects Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Civil Engineering Subjects",
                    style = MaterialTheme.typography.titleLarge,
                    color = SlateText
                )
                TextButton(onClick = onOpenSubjects) {
                    Text("View All", color = BluePrimary)
                }
            }
        }

        // Subjects Cards
        items(SubjectsRepository.subjects, key = { it.id }) { subject ->
            Card(
                onClick = { onSelectSubject(subject) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (subject.isAvailable) BlueSurfaceTint else Color.White
                ),
                border = BorderStroke(
                    width = 1.dp,
                    color = if (subject.isAvailable) BluePrimary.copy(alpha = 0.45f) else SlateOutline
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (subject.isAvailable) BluePrimary else Color(0xFFF1F5F9)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Layers,
                            contentDescription = null,
                            tint = if (subject.isAvailable) Color.White else SlateMuted
                        )
                    }
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (subject.isAvailable) "50 Questions · Active" else "Coming Soon",
                            style = MaterialTheme.typography.labelMedium,
                            color = if (subject.isAvailable) BluePrimary else SlateMuted
                        )
                        Text(
                            text = subject.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = SlateText
                        )
                        Text(
                            text = subject.description,
                            style = MaterialTheme.typography.bodyMedium,
                            color = SlateMuted,
                            maxLines = 2
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        tint = if (subject.isAvailable) BluePrimary else SlateMuted
                    )
                }
            }
        }
    }
}

@Composable
private fun StatCard(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    highlight: Boolean = false
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, SlateOutline)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = SlateMuted
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                color = if (highlight) BluePrimary else SlateText
            )
        }
    }
}
