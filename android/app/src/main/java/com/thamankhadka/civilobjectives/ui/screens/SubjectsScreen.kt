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
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.thamankhadka.civilobjectives.data.SubjectsRepository
import com.thamankhadka.civilobjectives.model.CivilSubject
import com.thamankhadka.civilobjectives.ui.theme.BluePrimary
import com.thamankhadka.civilobjectives.ui.theme.BlueSurfaceTint
import com.thamankhadka.civilobjectives.ui.theme.EmeraldCorrect
import com.thamankhadka.civilobjectives.ui.theme.SlateMuted
import com.thamankhadka.civilobjectives.ui.theme.SlateOutline
import com.thamankhadka.civilobjectives.ui.theme.SlateText

@Composable
fun SubjectsScreen(
    onOpenConcrete: () -> Unit,
    onSelectUpcoming: (CivilSubject) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column {
                Text(
                    text = "Civil Engineering Segments",
                    style = MaterialTheme.typography.headlineMedium,
                    color = SlateText
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Concrete Technology includes 50 objective questions with randomized 10-question mock tests.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = SlateMuted
                )
            }
        }

        items(SubjectsRepository.subjects, key = { it.id }) { subject ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(
                    width = 1.dp,
                    color = if (subject.isAvailable) BluePrimary.copy(alpha = 0.5f) else SlateOutline
                )
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(if (subject.isAvailable) BluePrimary else BlueSurfaceTint),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Layers,
                                contentDescription = null,
                                tint = if (subject.isAvailable) Color.White else BluePrimary
                            )
                        }

                        if (subject.isAvailable) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = null,
                                    tint = EmeraldCorrect,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "50 Questions Ready",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = EmeraldCorrect
                                )
                            }
                        } else {
                            Text(
                                text = "Question Bank Upcoming",
                                style = MaterialTheme.typography.labelMedium,
                                color = SlateMuted
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = subject.title,
                        style = MaterialTheme.typography.titleLarge,
                        color = SlateText
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = subject.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = SlateMuted
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Topics: ${subject.topics.joinToString(" · ")}",
                        style = MaterialTheme.typography.labelMedium,
                        color = SlateMuted
                    )

                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 14.dp),
                        color = SlateOutline
                    )

                    if (subject.isAvailable) {
                        Button(
                            onClick = onOpenConcrete,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = BluePrimary)
                        ) {
                            Text("Open Concrete Technology")
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    } else {
                        OutlinedButton(
                            onClick = { onSelectUpcoming(subject) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(46.dp),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, SlateOutline)
                        ) {
                            Text("View Syllabus Plan", color = SlateText)
                        }
                    }
                }
            }
        }
    }
}
