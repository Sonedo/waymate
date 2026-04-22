package org.waymate.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import org.waymate.ui.components.*
import org.waymate.ui.theme.*
import waymate.composeapp.generated.resources.Res
import waymate.composeapp.generated.resources.ic_car
import waymate.composeapp.generated.resources.ic_search

enum class RideTab { Scheduled, Completed }

@Composable
fun HomeScreen(
    scheduledRides: List<RideUiModel>,
    completedRides: List<RideUiModel>,
    onPublishRide: () -> Unit,
    onFindRide: () -> Unit,
    onRideClick: (RideUiModel) -> Unit,
    selectedNav: NavDestination = NavDestination.Home,
    onNavSelect: (NavDestination) -> Unit = {},
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableStateOf(RideTab.Scheduled) }
    val rides = if (selectedTab == RideTab.Scheduled) scheduledRides else completedRides

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Background)
    ) {
        // ── Header ─────────────────────────────────────────────────────────
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(start = 20.dp, end = 20.dp, top = 48.dp, bottom = 12.dp)
        ) {
            Text(
                text       = "Ваши поездки",
                fontSize   = 22.sp,
                fontWeight = FontWeight.Bold,
                color      = TextPrimary
            )
            Spacer(Modifier.height(12.dp))
            RideTabRow(selected = selectedTab, onSelect = { selectedTab = it })
        }

        // ── Rides list ──────────────────────────────────────────────────────
        if (rides.isEmpty()) {
            Box(
                modifier         = Modifier.weight(1f).fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text      = "Поездок пока нет",
                    color     = TextHint,
                    fontSize  = 14.sp,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            LazyColumn(
                modifier            = Modifier.weight(1f),
                contentPadding      = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(rides) { ride ->
                    RideCard(
                        ride     = ride,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onRideClick(ride) }
                    )
                }
            }
        }

        // ── Action buttons ──────────────────────────────────────────────────
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ActionButton(
                icon           = Res.drawable.ic_car,
                label          = "Опубликовать поездку",
                subtitle       = "Предложите поездку другим",
                containerColor = Green700,
                contentColor   = Color.White,
                onClick        = onPublishRide
            )
            ActionButton(
                icon           = Res.drawable.ic_search,
                label          = "Найти поездку",
                subtitle       = "Найдите попутчиков",
                containerColor = LimeBg,
                contentColor   = TextPrimary,
                onClick        = onFindRide
            )
        }

        // ── Bottom nav ──────────────────────────────────────────────────────
        BottomNavBar(selected = selectedNav, onSelect = onNavSelect)
    }
}

// ── Tab row ────────────────────────────────────────────────────────────────────

@Composable
private fun RideTabRow(selected: RideTab, onSelect: (RideTab) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xFFF0F0F0))
            .padding(3.dp)
    ) {
        RideTab.entries.forEach { tab ->
            val isSelected = tab == selected
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(17.dp))
                    .background(if (isSelected) Color.White else Color.Transparent)
                    .clickable { onSelect(tab) }
                    .padding(vertical = 7.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text       = if (tab == RideTab.Scheduled) "Запланированные" else "Завершённые",
                    fontSize   = 13.sp,
                    fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                    color      = if (isSelected) TextPrimary else TextSecondary
                )
            }
        }
    }
}

// ── Action button ──────────────────────────────────────────────────────────────

@Composable
private fun ActionButton(
    icon: DrawableResource,
    label: String,
    subtitle: String,
    containerColor: Color,
    contentColor: Color,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(containerColor)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment     = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = null,
            tint = contentColor,
            modifier = Modifier.size(26.dp)
        )
        Column {
            Text(text = label,    fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = contentColor)
            Text(text = subtitle, fontSize = 11.sp, color = contentColor.copy(alpha = 0.75f))
        }
    }
}
