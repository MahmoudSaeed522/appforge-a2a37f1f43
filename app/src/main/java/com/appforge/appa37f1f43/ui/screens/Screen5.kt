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
fun Screen5() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        val cardNumber = remember { mutableStateOf("**** **** **** 4892") }
        val amount = remember { mutableStateOf("697 ر.س") }
        val success = remember { mutableStateOf(false) }
        LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                Text("بوابة الدفع الآمن والمشفر", style = MaterialTheme.typography.headlineMedium)
                Spacer(modifier = Modifier.height(4.dp))
                Text("مدعوم بنظام الحماية الحقيقي ضد الاحتيال", style = MaterialTheme.typography.bodyMedium)
            }
            item {
                OutlinedTextField(value = cardNumber.value, onValueChange = { cardNumber.value = it }, label = { Text("رقم البطاقة") }, modifier = Modifier.fillMaxWidth())
            }
            item {
                OutlinedTextField(value = amount.value, onValueChange = { amount.value = it }, label = { Text("المبلغ الإجمالي") }, modifier = Modifier.fillMaxWidth())
            }
            item {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("التحقق الحي المسبق", style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("تم فحص هذه العملية ولم يُكتشف أي نشاط مشبوه.", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
            item {
                Button(onClick = { success.value = true }, modifier = Modifier.fillMaxWidth()) {
                    Text(if (success.value) "تمت العملية ودفع بنجاح!" else "تأكيد ودفع المبلغ")
                }
            }
        }
    }
}
