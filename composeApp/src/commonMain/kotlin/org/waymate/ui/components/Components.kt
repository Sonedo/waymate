package org.waymate.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.painterResource
import org.waymate.ui.theme.*
import waymate.composeapp.generated.resources.Res
import waymate.composeapp.generated.resources.ic_home
import waymate.composeapp.generated.resources.ic_message
import waymate.composeapp.generated.resources.ic_user
import waymate.composeapp.generated.resources.logo

// ── logo ──────────────────────────────────────────────────────────────────────

enum class LogoSize { Large, Small }

@Composable
fun WaymateLogo(size: LogoSize = LogoSize.Large) {
    Row(
        verticalAlignment    = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        WaymateIcon(if (size == LogoSize.Large) 176 else 120)
    }
}

@Composable
private fun WaymateIcon(sizeDp: Int) {
    // TODO: replace with actual SVG:
     Image(
         painterResource(Res.drawable.logo),
         contentDescription = null,
         modifier = Modifier.size(Dp(sizeDp.toFloat()))
     )
}

// ── Role badge ────────────────────────────────────────────────────────────────

enum class RideRole { Driver, Passenger }

@Composable
fun RoleBadge(role: RideRole) {
    val (bg, textColor, label) = when (role) {
        RideRole.Driver    -> Triple(BadgeDriverBg, BadgeDriverText, "Водитель")
        RideRole.Passenger -> Triple(BadgePassBg,   BadgePassText,   "Пассажир")
    }
    Text(
        text       = label,
        color      = textColor,
        fontSize   = 11.sp,
        fontWeight = FontWeight.SemiBold,
        modifier   = Modifier
            .background(bg, RoundedCornerShape(10.dp))
            .padding(horizontal = 10.dp, vertical = 3.dp)
    )
}

// ── Route display ─────────────────────────────────────────────────────────────

@Composable
fun RouteColumn(from: String, to: String, modifier: Modifier = Modifier) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(0.dp)) {
        RoutePoint(address = from, isStart = true)
        RouteDivider()
        RoutePoint(address = to, isStart = false)
    }
}

@Composable
private fun RoutePoint(address: String, isStart: Boolean) {
    Row(
        verticalAlignment     = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Box(
            Modifier
                .size(10.dp)
                .clip(CircleShape)
                .background(if (isStart) Green700 else LimeGreen)
        )
        Text(text = address, style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
    }
}

@Composable
private fun RouteDivider() {
    Row {
        Spacer(Modifier.width(3.dp))
        Column(
            modifier                  = Modifier.padding(vertical = 3.dp),
            verticalArrangement       = Arrangement.spacedBy(3.dp),
            horizontalAlignment       = Alignment.CenterHorizontally
        ) {
            repeat(2) {
                Box(Modifier.size(3.dp).clip(CircleShape).background(CardBorder))
            }
        }
    }
}

// ── Ride card ─────────────────────────────────────────────────────────────────

data class RideUiModel(
    val time: String,
    val role: RideRole,
    val from: String,
    val to: String,
    val seatsAvailable: Int? = null
)

@Composable
fun RideCard(ride: RideUiModel, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(CardBg, RoundedCornerShape(14.dp))
            .border(1.dp, CardBorder, RoundedCornerShape(14.dp))
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier              = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment     = Alignment.CenterVertically
        ) {
            Text(
                text  = ride.time,
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
            )
            RoleBadge(ride.role)
        }

        RouteColumn(from = ride.from, to = ride.to)

        ride.seatsAvailable?.let { seats ->
            Text(
                text     = "$seats места свободно",
                style    = MaterialTheme.typography.bodySmall,
                color    = TextHint,
                modifier = Modifier.fillMaxWidth().wrapContentWidth(Alignment.End)
            )
        }
    }
}

// ── Bottom navigation ─────────────────────────────────────────────────────────

enum class NavDestination { Home, Chats, Profile }

@Composable
fun BottomNavBar(
    selected: NavDestination,
    onSelect: (NavDestination) -> Unit,
    modifier: Modifier = Modifier
) {
    val items = listOf(
        Triple(NavDestination.Home,    Res.drawable.ic_home, "Главная"),
        Triple(NavDestination.Chats,   Res.drawable.ic_message, "Диалоги"),
        Triple(NavDestination.Profile, Res.drawable.ic_user, "Профиль"),
    )

    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(CardBg)
            .border(width = 1.dp, color = CardBorder, shape = RoundedCornerShape(0.dp))
            .padding(bottom = 16.dp, top = 8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        items.forEach { (destination, icon, label) ->
            val tint = if (destination == selected) Green700 else TextHint
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { onSelect(destination) }
                    .padding(vertical = 4.dp)
            ) {
                Icon(
                    painterResource(icon),
                    tint = tint,
                    contentDescription = destination.name,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text  = label,
                    style = MaterialTheme.typography.bodySmall,
                    color = tint
                )
            }
        }
    }
}
