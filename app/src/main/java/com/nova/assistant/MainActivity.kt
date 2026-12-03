package com.nova.assistant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.ui.text.input.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Night = Color(0xFF08090D)
private val Panel = Color(0xFF15171E)
private val Red = Color(0xFFFF2548)
private val SoftRed = Color(0xFFFF647A)
private val Muted = Color(0xFF9296A3)
private val White = Color(0xFFF7F7FA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NovaFuryApp() }
    }
}

private enum class NovaPage { VOICE, PROFILE, UPDATE }

@Composable
fun NovaFuryApp() {
    var page by remember { mutableStateOf(NovaPage.VOICE) }
    var profileName by remember { mutableStateOf("") }
    var profileAbout by remember { mutableStateOf("") }

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = Night) {
            Box(modifier = Modifier.fillMaxSize()) {
                LiquidBackground()
                when (page) {
                    NovaPage.VOICE -> VoiceScreen(
                        onProfile = { page = NovaPage.PROFILE },
                        onUpdate = { page = NovaPage.UPDATE }
                    )
                    NovaPage.PROFILE -> ProfileScreen(
                        name = profileName,
                        about = profileAbout,
                        onNameChange = { profileName = it },
                        onAboutChange = { profileAbout = it },
                        onBack = { page = NovaPage.VOICE },
                        onSave = { page = NovaPage.VOICE }
                    )
                    NovaPage.UPDATE -> UpdateScreen(onBack = { page = NovaPage.VOICE })
                }
            }
        }
    }
}

@Composable
private fun LiquidBackground() {
    val transition = rememberInfiniteTransition(label = "background")
    val drift by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(6500, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "drift"
    )
    Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF160A11), Night, Color(0xFF090B12))))) {
        Box(
            Modifier
                .align(Alignment.TopEnd)
                .padding(top = (30 + drift * 35).dp, end = (-65).dp)
                .size(230.dp)
                .blur(75.dp)
                .background(Red.copy(alpha = 0.20f), CircleShape)
        )
        Box(
            Modifier
                .align(Alignment.BottomStart)
                .padding(start = (-80).dp, bottom = (40 + drift * 25).dp)
                .size(210.dp)
                .blur(80.dp)
                .background(Color(0xFF6C1830).copy(alpha = 0.20f), CircleShape)
        )
        Canvas(Modifier.fillMaxSize()) {
            val step = 34.dp.toPx()
            for (x in 0..(size.width / step).toInt()) {
                for (y in 0..(size.height / step).toInt()) {
                    drawCircle(Color.White.copy(alpha = 0.025f), radius = 1.dp.toPx(), center = androidx.compose.ui.geometry.Offset(x * step, y * step))
                }
            }
        }
    }
}

@Composable
private fun VoiceScreen(onProfile: () -> Unit, onUpdate: () -> Unit) {
    val pulse = rememberInfiniteTransition(label = "voicePulse")
    val scale by pulse.animateFloat(
        initialValue = 0.94f,
        targetValue = 1.06f,
        animationSpec = infiniteRepeatable(tween(1700, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "orbScale"
    )
    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 22.dp, vertical = 18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier.size(43.dp).clip(RoundedCornerShape(14.dp))
                    .background(Brush.linearGradient(listOf(Red, Color(0xFF8E102B))))
                    .border(1.dp, Color.White.copy(alpha = 0.24f), RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text("N", color = White, fontSize = 24.sp, fontWeight = FontWeight.Black)
            }
            Spacer(Modifier.width(11.dp))
            Column(Modifier.weight(1f)) {
                Text("NOVA FURY", color = White, fontSize = 17.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 2.sp)
                Text("PERSONAL AI ASSISTANT", color = Muted, fontSize = 8.sp, letterSpacing = 1.7.sp)
            }
            Box(
                Modifier.clip(CircleShape).background(Color(0xFF1B2520)).border(1.dp, Color(0xFF315C43), CircleShape).padding(horizontal = 10.dp, vertical = 6.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(6.dp).background(Color(0xFF52E39A), CircleShape))
                    Spacer(Modifier.width(6.dp))
                    Text("READY", color = Color(0xFF8DEAB5), fontSize = 9.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                }
            }
        }

        Spacer(Modifier.height(24.dp))
        Text("YOUR AI. YOUR WORLD.", color = Muted, fontSize = 10.sp, letterSpacing = 2.4.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))
        Text("Hello, I'm Nova", color = White, fontSize = 29.sp, fontWeight = FontWeight.Bold)
        Text("Your personal assistant, always ready.", color = Muted, fontSize = 12.sp)

        Spacer(Modifier.weight(1f))
        Box(contentAlignment = Alignment.Center, modifier = Modifier.size(270.dp)) {
            Canvas(Modifier.fillMaxSize()) {
                val center = this.center
                listOf(104f, 121f, 136f).forEachIndexed { index, radius ->
                    drawCircle(
                        color = Red.copy(alpha = 0.15f - index * 0.025f),
                        radius = radius.dp.toPx() * scale,
                        center = center,
                        style = Stroke(width = if (index == 0) 1.8.dp.toPx() else 1.dp.toPx())
                    )
                }
                drawCircle(
                    brush = Brush.radialGradient(listOf(Color(0xFFFF7588), Red, Color(0xFF4A0718))),
                    radius = 82.dp.toPx() * scale,
                    center = center
                )
                drawCircle(Color.White.copy(alpha = 0.17f), radius = 62.dp.toPx() * scale, center = center, style = Stroke(2.dp.toPx()))
                drawCircle(Color.White.copy(alpha = 0.10f), radius = 72.dp.toPx() * scale, center = center, style = Stroke(1.dp.toPx()))
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("N", color = White, fontSize = 76.sp, fontWeight = FontWeight.Black)
                Text("NOVA", color = White.copy(alpha = 0.9f), fontSize = 10.sp, letterSpacing = 4.sp, fontWeight = FontWeight.Bold)
            }
        }
        Spacer(Modifier.height(12.dp))
        Text("TAP TO START", color = SoftRed, fontSize = 10.sp, letterSpacing = 2.2.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(7.dp))
        Text("Voice interaction will be available soon", color = Muted, fontSize = 11.sp, textAlign = TextAlign.Center)
        Spacer(Modifier.weight(1f))

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            SmallOptionCard(
                modifier = Modifier.weight(1f),
                title = "PROFILE",
                subtitle = "Your identity",
                symbol = "◎",
                onClick = onProfile
            )
            SmallOptionCard(
                modifier = Modifier.weight(1f),
                title = "UPDATE",
                subtitle = "App version",
                symbol = "↻",
                onClick = onUpdate
            )
        }
        Spacer(Modifier.height(14.dp))
        Text("NOVA FURY  •  BUILT FOR YOU", color = Color(0xFF555966), fontSize = 8.sp, letterSpacing = 1.5.sp)
    }
}

@Composable
private fun SmallOptionCard(
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String,
    symbol: String,
    onClick: () -> Unit
) {
    Row(
        modifier = modifier.height(72.dp)
            .shadow(12.dp, RoundedCornerShape(19.dp))
            .clip(RoundedCornerShape(19.dp))
            .background(Brush.linearGradient(listOf(Color(0xFF24202A), Color(0xFF13151C))))
            .border(1.dp, Color.White.copy(alpha = 0.09f), RoundedCornerShape(19.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 13.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier.size(38.dp).clip(RoundedCornerShape(13.dp))
                .background(Red.copy(alpha = 0.15f))
                .border(1.dp, Red.copy(alpha = 0.25f), RoundedCornerShape(13.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(symbol, color = SoftRed, fontSize = 23.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.width(10.dp))
        Column {
            Text(title, color = White, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.sp)
            Spacer(Modifier.height(3.dp))
            Text(subtitle, color = Muted, fontSize = 9.sp)
        }
    }
}

@Composable
private fun ProfileScreen(
    name: String,
    about: String,
    onNameChange: (String) -> Unit,
    onAboutChange: (String) -> Unit,
    onBack: () -> Unit,
    onSave: () -> Unit
) {
    Column(Modifier.fillMaxSize().padding(22.dp)) {
        Header(title = "YOUR PROFILE", onBack = onBack)
        Spacer(Modifier.height(28.dp))
        Text("Let Nova know you", color = White, fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(7.dp))
        Text("Add a few details so your assistant can understand your context.", color = Muted, fontSize = 12.sp)
        Spacer(Modifier.height(28.dp))
        Text("YOUR NAME", color = SoftRed, fontSize = 10.sp, letterSpacing = 1.5.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(9.dp))
        GlassInput(value = name, onValueChange = onNameChange, hint = "Enter your name")
        Spacer(Modifier.height(20.dp))
        Text("ABOUT YOU", color = SoftRed, fontSize = 10.sp, letterSpacing = 1.5.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(9.dp))
        GlassInput(value = about, onValueChange = onAboutChange, hint = "Your interests, goals, or anything Nova should know", multiline = true)
        Spacer(Modifier.height(12.dp))
        Text("Your profile is stored only in this app for now.", color = Muted, fontSize = 10.sp)
        Spacer(Modifier.weight(1f))
        ActionButton(text = "SAVE PROFILE", onClick = onSave)
    }
}

@Composable
private fun UpdateScreen(onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(22.dp)) {
        Header(title = "APP UPDATE", onBack = onBack)
        Spacer(Modifier.height(38.dp))
        Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            Box(
                Modifier.size(118.dp).clip(CircleShape)
                    .background(Red.copy(alpha = 0.12f))
                    .border(1.dp, Red.copy(alpha = 0.35f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text("↻", color = SoftRed, fontSize = 66.sp, fontWeight = FontWeight.Light)
            }
        }
        Spacer(Modifier.height(26.dp))
        Text("Nova Fury", color = White, fontSize = 26.sp, fontWeight = FontWeight.Bold, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
        Spacer(Modifier.height(8.dp))
        Text("Current build • Version 1.0", color = Muted, fontSize = 12.sp, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
        Spacer(Modifier.height(28.dp))
        GlassPanel {
            Text("UPDATE STATUS", color = SoftRed, fontSize = 10.sp, letterSpacing = 1.5.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(9.dp))
            Text("Online update checking is not connected yet.", color = White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(6.dp))
            Text("When the update service is added, Nova will be able to check for new versions here.", color = Muted, fontSize = 11.sp)
        }
        Spacer(Modifier.weight(1f))
        ActionButton(text = "BACK TO NOVA", onClick = onBack)
    }
}

@Composable
private fun Header(title: String, onBack: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            Modifier.size(42.dp).clip(RoundedCornerShape(14.dp))
                .background(Panel).border(1.dp, Color.White.copy(alpha = 0.10f), RoundedCornerShape(14.dp))
                .clickable(onClick = onBack),
            contentAlignment = Alignment.Center
        ) { Text("‹", color = White, fontSize = 30.sp) }
        Spacer(Modifier.width(14.dp))
        Text(title, color = White, fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.8.sp)
    }
}

@Composable
private fun GlassInput(
    value: String,
    onValueChange: (String) -> Unit,
    hint: String,
    multiline: Boolean = false
) {
    Box(
        Modifier.fillMaxWidth()
            .height(if (multiline) 142.dp else 54.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFF171922))
            .border(1.dp, Color.White.copy(alpha = 0.10f), RoundedCornerShape(16.dp))
            .padding(16.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        if (value.isEmpty()) Text(hint, color = Color(0xFF666B78), fontSize = 12.sp)
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            textStyle = androidx.compose.ui.text.TextStyle(color = White, fontSize = 13.sp),
            keyboardOptions = KeyboardOptions(keyboardType = if (multiline) KeyboardType.Text else KeyboardType.Text),
            singleLine = !multiline
        )
    }
}

@Composable
private fun GlassPanel(content: @Composable () -> Unit) {
    Column(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp))
            .background(Brush.linearGradient(listOf(Color(0xFF24202A), Color(0xFF14161D))))
            .border(1.dp, Color.White.copy(alpha = 0.10f), RoundedCornerShape(20.dp))
            .padding(18.dp)
    ) { content() }
}

@Composable
private fun ActionButton(text: String, onClick: () -> Unit) {
    Box(
        Modifier.fillMaxWidth().height(54.dp)
            .shadow(12.dp, RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .background(Brush.horizontalGradient(listOf(Color(0xFFFF4965), Color(0xFFB90F32))))
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(text, color = White, fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.5.sp)
    }
}
