package org.waymate.ui.navigation

import androidx.navigation.NavHostController
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.waymate.ui.components.NavDestination
import org.waymate.ui.components.RideRole
import org.waymate.ui.components.RideUiModel
import org.waymate.ui.screens.auth.SignInScreen
import org.waymate.ui.screens.home.HomeScreen
import org.waymate.ui.screens.onboarding.OnboardingScreen

object Routes {
    const val ONBOARDING = "onboarding"
    const val SIGN_IN    = "sign_in"
    const val HOME       = "home"
}

@Composable
fun WaymateNavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = Routes.ONBOARDING
) {
    NavHost(
        navController    = navController,
        startDestination = startDestination,
        modifier         = modifier
    ) {
        composable(Routes.ONBOARDING) {
            OnboardingScreen(
                onContinue = {
                    navController.navigate(Routes.SIGN_IN) {
                        popUpTo(Routes.ONBOARDING) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.SIGN_IN) {
            SignInScreen(
                onYandexSignIn = { navController.navigate(Routes.HOME) { popUpTo(Routes.SIGN_IN) { inclusive = true } } },
                onVkSignIn     = { navController.navigate(Routes.HOME) { popUpTo(Routes.SIGN_IN) { inclusive = true } } },
                onTermsClick   = { /* open browser */ },
                onPrivacyClick = { /* open browser */ }
            )
        }

        composable(Routes.HOME) {
            HomeScreen(
                scheduledRides = sampleRides,
                completedRides = emptyList(),
                onPublishRide  = { /* navigate to publish flow */ },
                onFindRide     = { /* navigate to search */ },
                onRideClick    = { /* navigate to ride details */ },
                onNavSelect    = { dest ->
                    when (dest) {
                        NavDestination.Chats   -> { /* navigate to chats */ }
                        NavDestination.Profile -> { /* navigate to profile */ }
                        else -> {}
                    }
                }
            )
        }
    }
}

private val sampleRides = listOf(
    RideUiModel(
        time           = "Сегодня, 8:30",
        role           = RideRole.Driver,
        from           = "ул. Советская, 15",
        to             = "ул. Московская, 185",
        seatsAvailable = 2
    ),
    RideUiModel(
        time = "Сегодня, 14:30",
        role = RideRole.Passenger,
        from = "ул. Московская, 185",
        to   = "ул. Советская, 15"
    ),
)
