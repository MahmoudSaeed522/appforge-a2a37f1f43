package com.appforge.appa37f1f43

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.appforge.appa37f1f43.ui.screens.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = lightColorScheme(primary = Color(0xFF2F81F7))) {
                AppRoot()
            }
        }
    }
}

private val screenTitles = listOf("الرئيسية والمنتجات", "العروض الخاصة", "إدارة السلة", "بطاقات الحماية", "الدفع الآمن")

private val screens: List<@Composable () -> Unit> = listOf({ Screen1() }, { Screen2() }, { Screen3() }, { Screen4() }, { Screen5() })

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppRoot() {
    var index by remember { mutableIntStateOf(0) }
    Scaffold(
        topBar = {
            Column {
                TopAppBar(title = { Text("متجر") })
                ScrollableTabRow(selectedTabIndex = index, edgePadding = 8.dp) {
                    screenTitles.forEachIndexed { i, title ->
                        Tab(selected = index == i, onClick = { index = i }, text = { Text(title, maxLines = 1) })
                    }
                }
            }
        }
    ) { pad ->
        Box(Modifier.padding(pad)) {
            screens[index]()
        }
    }
}
