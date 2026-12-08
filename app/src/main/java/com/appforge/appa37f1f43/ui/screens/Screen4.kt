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
        val shieldActive = remember { mutableStateOf(true) }
        LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                Text("بطاقات الحماية ضد الاحتيال", style = MaterialTheme.typography.headlineMedium)
                Spacer(modifier = Modifier.height(4.dp))
                Text("حماية ذكية وعصرية ضد العمليات الوهمية والمشبوهة", style = MaterialTheme.typography.bodyMedium)
            }
            item {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("درع الحماية الواقعي", style = MaterialTheme.typography.titleMedium)
                            Switch(checked = shieldActive.value, onCheckedChange = { shieldActive.value = it })
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(if (shieldActive.value) "الحماية نشطة: يتم رصد أي عملية غير مصرح بها فوراً." else "الحماية متوقفة! يرجى التفعيل لضمان الأمان.", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
            item {
                Text("السجل الحي للعمليات المؤمنة", style = MaterialTheme.typography.titleLarge)
            }
            items(listOf("تم إيقاف محاولة دفع وهمية بقيمة 1200 ر.س - قبل ثوانٍ", "عملية شراء سليمة بقيمة 299 ر.س - منذ 15 دقيقة", "تحقق ثنائي ناجح لبطاقة الائتمان - منذ ساعة")) { log ->
                OutlinedCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(log, style = MaterialTheme.typography.bodyMedium)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("حالة الحماية: مؤمن 100%", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        }
    }
}
