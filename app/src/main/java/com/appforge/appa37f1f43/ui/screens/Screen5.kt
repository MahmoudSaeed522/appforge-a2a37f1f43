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
        Column{val name=remember{mutableStateOf(\"\")};val address=remember{mutableStateOf(\"\")};val card=remember{mutableStateOf(\"\")};TextField(value=name.value,onValueChange={name.value=it},label={Text(\"الاسم\")});TextField(value=address.value,onValueChange={address.value=it},label={Text(\"العنوان\")});TextField(value=card.value,onValueChange={card.value=it},label={Text(\"رقم البطاقة\")});Spacer(Modifier.height(8.dp));Button(onClick={}){Text(\"إتمام الدفع\")}}
    }
}
