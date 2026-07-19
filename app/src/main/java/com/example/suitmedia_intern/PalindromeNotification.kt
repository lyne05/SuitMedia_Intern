package com.example.suitmedia_intern

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

data class PalindromeNotificationState(val message: String, val isSuccess: Boolean, val id: Long)

@Composable
fun PalindromeNotification(notification: PalindromeNotificationState?, onDismiss: () -> Unit) {
    if (notification != null) LaunchedEffect(notification.id) { delay(2_500); onDismiss() }
    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.TopCenter) {
        AnimatedVisibility(visible = notification != null, enter = slideInVertically(animationSpec = tween(220)) { -it } + fadeIn(animationSpec = tween(220)), exit = slideOutVertically(animationSpec = tween(180)) { -it } + fadeOut(animationSpec = tween(180))) {
            notification?.let { item ->
                Surface(modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 36.dp).wrapContentSize(), shape = RoundedCornerShape(14.dp), color = Color.White, shadowElevation = 12.dp) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(text = if (item.isSuccess) "\u2713" else "\u00D7", modifier = Modifier.size(32.dp).clip(CircleShape).background(if (item.isSuccess) Color(0xFF236F8D) else Color(0xFFC94C4C)).wrapContentSize(Alignment.Center), color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Text(item.message, color = Color(0xFF25313A), fontSize = 15.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
