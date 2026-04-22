package org.waymate.ui.screens.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.painterResource
import org.waymate.ui.components.LogoSize
import org.waymate.ui.components.WaymateLogo
import org.waymate.ui.theme.*
import waymate.composeapp.generated.resources.Res
import waymate.composeapp.generated.resources.onboarding_car

@Composable
fun OnboardingScreen(
    onContinue: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(Modifier.height(64.dp))

        WaymateLogo(size = LogoSize.Large)

        Spacer(Modifier.height(6.dp))

        Text(
            text       = "Не такси. Просто по пути",
            fontSize   = 24.sp,
            fontWeight = FontWeight.Medium,
            color      = Green900
        )

        Spacer(Modifier.height(40.dp))

        Image(
            painterResource(Res.drawable.onboarding_car),
            contentDescription = null,
            modifier = Modifier.size(317.dp, 168.dp)
        )

        Spacer(Modifier.height(50.dp))

        Text(
            text       = "Экономьте время, деньги\nи помогайте городу дышать свободнее.",
            fontSize   = 24.sp,
            lineHeight = 22.sp,
            color      = TextPrimary,
            textAlign  = TextAlign.Center,
        )

        Spacer(Modifier.weight(1f))

        Button(
            onClick  = onContinue,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape  = RoundedCornerShape(28.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Green700)
        ) {
            Text(
                text       = "Далее",
                fontSize   = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color      = Color.White
            )
        }

        Spacer(Modifier.height(32.dp))
    }
}
