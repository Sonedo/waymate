package org.waymate.ui.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.painterResource
import org.waymate.ui.components.LogoSize
import org.waymate.ui.components.WaymateLogo
import org.waymate.ui.theme.*
import waymate.composeapp.generated.resources.Res
import waymate.composeapp.generated.resources.ic_vk
import waymate.composeapp.generated.resources.ic_yandex

@Composable
fun SignInScreen(
    onYandexSignIn: () -> Unit,
    onVkSignIn: () -> Unit,
    onTermsClick: () -> Unit,
    onPrivacyClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(Modifier.height(56.dp))

        WaymateLogo(size = LogoSize.Small)

        Spacer(Modifier.height(20.dp))

        Text(
            text       = "Войдите в приложение\nчерез аккаунт",
            fontSize   = 32.sp,
            fontWeight = FontWeight.Bold,
            color      = TextPrimary,
            textAlign  = TextAlign.Center,
            lineHeight = 30.sp,
        )

        Spacer(Modifier.height(8.dp))

        Text(
            text     = "Это безопасно и быстро",
            fontSize = 20.sp,
            color    = TextSecondary,
            lineHeight = 22.sp
        )

        Spacer(Modifier.height(48.dp))

        SocialButton(
            label       = "Продолжить с Яндекс.Паспорт",
            iconContent = { YandexIcon() },
            onClick     = onYandexSignIn
        )

        Spacer(Modifier.height(12.dp))

        SocialButton(
            label       = "Продолжить с VK ID",
            iconContent = { VkIcon() },
            onClick     = onVkSignIn
        )

        Spacer(Modifier.weight(1f))

        LegalText(onTermsClick = onTermsClick, onPrivacyClick = onPrivacyClick)

        Spacer(Modifier.height(32.dp))
    }
}

@Composable
private fun SocialButton(
    label: String,
    iconContent: @Composable () -> Unit,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(SocialBg)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment     = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        iconContent()
        Text(
            text       = label,
            fontSize   = 14.sp,
            fontWeight = FontWeight.Medium,
            color      = TextPrimary
        )
    }
}

@Composable
private fun YandexIcon() {
    Icon(
        painter = painterResource(Res.drawable.ic_yandex),
        contentDescription = null,
        tint = Color.Unspecified,
        modifier           = Modifier.size(30.dp)
    )
}

@Composable
private fun VkIcon() {
    Icon(
        painter = painterResource(Res.drawable.ic_vk),
        contentDescription = null,
        tint = Color.Unspecified,
        modifier           = Modifier.size(30.dp)
    )
}

@Composable
private fun LegalText(
    onTermsClick: () -> Unit,
    onPrivacyClick: () -> Unit
) {
    val text = buildAnnotatedString {
        withStyle(SpanStyle(color = TextSecondary, fontSize = 12.sp)) {
            append("Продолжая, Вы соглашаетесь с\n")
        }
        pushStringAnnotation("terms", "terms")
        withStyle(SpanStyle(color = Green700, fontSize = 12.sp)) { append("Условиями использования") }
        pop()
        withStyle(SpanStyle(color = TextSecondary, fontSize = 12.sp)) { append(" и ") }
        pushStringAnnotation("privacy", "privacy")
        withStyle(SpanStyle(color = Green700, fontSize = 12.sp)) { append("Политикой конфиденциальности") }
        pop()
    }

    ClickableText(
        text  = text,
        style = TextStyle(textAlign = TextAlign.Center, lineHeight = 18.sp),
        onClick = { offset ->
            text.getStringAnnotations("terms",   offset, offset).firstOrNull()?.let { onTermsClick() }
            text.getStringAnnotations("privacy", offset, offset).firstOrNull()?.let { onPrivacyClick() }
        }
    )
}
