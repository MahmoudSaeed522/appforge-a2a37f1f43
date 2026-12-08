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
fun Screen3() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        val checkedOut = remember { mutableStateOf(false) }
        LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                Text("سلة المشتريات", style = MaterialTheme.typography.headlineMedium)
            }
            items(listOf("ساعة ذكية متطورة (x1) - 299 ر.س", "سماعات لاسلكية (x2) - 398 ر.س")) { item ->
                OutlinedCard(modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(item, style = MaterialTheme.typography.bodyLarge)
                        AssistChip(onClick = {}, label = { Text("حذف") })
                    }
                }
            }
            item {
                Divider()
                Spacer(modifier = Modifier.height(8.dp))
                Text("المجموع الكلي: 697 ر.س", style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(12.dp))
                Button(onClick = { checkedOut.value = true }, modifier = Modifier.fillMaxWidth()) {
                    Text(if (checkedOut.value) "تم الطلب بنجاح!" else "إتمام الشراء الآمن")
                }
            }
        }
    }
}
