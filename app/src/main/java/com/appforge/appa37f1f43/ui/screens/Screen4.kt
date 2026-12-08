package com.appforge.appa37f1f43.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Screen4() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Column{val items=remember{mutableStateOf(listOf(\"هاتف\",\"سماعات\"))};LazyColumn{items(items.value){prod->Card(Modifier.padding(8.dp)){Row{Text(prod,style=MaterialTheme.typography.bodyLarge);Spacer(Modifier.weight(1f));Text(\"السعر: 199 ر.س\",style=MaterialTheme.typography.bodyMedium)}}}};Divider();Text(\"الإجمالي: 398 ر.س\",style=MaterialTheme.typography.titleMedium);Spacer(Modifier.height(8.dp));Button(onClick={}){Text(\"متابعة إلى الدفع\")}}
    }
}
