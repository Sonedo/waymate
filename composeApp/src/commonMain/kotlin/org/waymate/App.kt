package org.waymate

import androidx.compose.runtime.Composable
import org.waymate.ui.navigation.WaymateNavGraph
import org.waymate.ui.theme.WaymateTheme

@Composable
fun App() {
    WaymateTheme {
        WaymateNavGraph()
    }
}