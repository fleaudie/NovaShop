package com.fleaudie.novashop.core.designsystem
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
@Composable fun NovaTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
 MaterialTheme(colorScheme=if(darkTheme) dark else light, typography=Typography(displaySmall=TextStyle(fontSize=36.sp,lineHeight=42.sp,fontWeight=FontWeight.Bold), headlineMedium=TextStyle(fontSize=28.sp,lineHeight=34.sp,fontWeight=FontWeight.Bold), titleLarge=TextStyle(fontSize=20.sp,lineHeight=26.sp,fontWeight=FontWeight.SemiBold), bodyLarge=TextStyle(fontSize=16.sp,lineHeight=24.sp), bodyMedium=TextStyle(fontSize=14.sp,lineHeight=20.sp)), shapes=Shapes(small=RoundedCornerShape(12.dp),medium=RoundedCornerShape(16.dp),large=RoundedCornerShape(24.dp)), content=content)
}
