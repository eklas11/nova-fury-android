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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val NovaBackground = Color(0xFF08090D)
private val NovaSurface = Color(0xFF171922)
private val NovaRed = Color(0xFFFF294D)
private val NovaPink = Color(0xFFFF7187)
private val NovaWhite = Color(0xFFF8F8FC)
private val NovaMuted = Color(0xFF9296A4)

private enum class NovaScreen {
    VOICE, PROFILE, UPDATE
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NovaFuryApp()
        }
    }
}

@Composable
fun NovaFuryApp() {
    var currentScreen by remember { mutableStateOf(NovaScreen.VOICE) }
    var profileName by remember { mutableStateOf("") }
    var profileDetails by remember { mutableStateOf("") }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = NovaBackground
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                NovaBackdrop()

                when (currentScreen) {
                    NovaScreen.VOICE -> NovaVoiceScreen(
                        onProfileClick = { currentScreen = NovaScreen.PROFILE },
                        onUpdateClick = { currentScreen = NovaScreen.UPDATE }
                    )

                    NovaScreen.PROFILE -> NovaProfileScreen(
                        name = profileName,
                        details = profileDetails,
                        onNameChange = { profileName = it },
                        onDetailsChange = { profileDetails = it },
                        onBack = { currentScreen = NovaScreen.VOICE },
                        onSave = { currentScreen = NovaScreen.VOICE }
                    )

                    NovaScreen.UPDATE -> NovaUpdateScreen(
                        onBack = { currentScreen = NovaScreen.VOICE }
                    )
                }
            }
        }
    }
}

@Composable
private fun NovaBackdrop() {
    val transition = rememberInfiniteTransition(label = "nova_background")
    val movement by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(5200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "background_movement"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF190A12),
                        NovaBackground,
                        Color(0xFF0B0C13)
                    )
                )
            )
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val spacing = 32.dp.toPx()
            var x = 0f
            while (x < size.width) {
                var y = 0f
                while (y < size.height) {
                    drawCircle(
                        color = Color.White.copy(alpha = 0.035f),
                        radius = 1.dp.toPx(),
                        center = Offset(x, y)
                    )
                    y += spacing
                }
                x += spacing
            }

            drawCircle(
                color = NovaRed.copy(alpha = 0.075f + movement * 0.025f),
                radius = 145.dp.toPx(),
                center = Offset(size.width * 0.94f, size.height * 0.12f)
            )
            drawCircle(
                color = Color(0xFF8E1738).copy(alpha = 0.07f),
                radius = 125.dp.toPx(),
                center = Offset(size.width * 0.04f, size.height * 0.88f)
            )
        }
    }
}

@Composable
private fun NovaVoiceScreen(
    onProfileClick: () -> Unit,
    onUpdateClick: () -> Unit
) {
    val pulseTransition = rememberInfiniteTransition(label = "nova_orb")
    val orbScale by pulseTransition.animateFloat(
        initialValue = 0.96f,
        targetValue = 1.04f,
        animationSpec = infiniteRepeatable(
            animation = tween(1600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "orb_scale"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 21.dp, vertical = 17.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(
                        Brush.linearGradient(
                            listOf(NovaRed, Color(0xFF8D102D))
                        )
                    )
                    .border(
                        1.dp,
                        Color.White.copy(alpha = 0.24f),
                        RoundedCornerShape(14.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "N",
                    color = NovaWhite,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Black
                )
            }

            Spacer(modifier = Modifier.width(11.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "NOVA FURY",
                    color = NovaWhite,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 2.sp
                )
                Text(
                    text = "PERSONAL AI ASSISTANT",
                    color = NovaMuted,
                    fontSize = 8.sp,
                    letterSpacing = 1.4.sp
                )
            }

            Row(
                modifier = Modifier
                    .clip(CircleShape)
                    .background(Color(0xFF14241D))
                    .border(1.dp, Color(0xFF315D45), CircleShape)
                    .padding(horizontal = 10.dp, vertical = 7.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .background(Color(0xFF59E49C), CircleShape)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "READY",
                    color = Color(0xFF91E9B6),
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.8.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = "YOUR AI. YOUR WORLD.",
            color = NovaMuted,
            fontSize = 10.sp,
            letterSpacing = 2.2.sp,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Hello, I'm Nova",
            color = NovaWhite,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(5.dp))
        Text(
            text = "Your personal assistant, always ready.",
            color = NovaMuted,
            fontSize = 12.sp
        )

        Spacer(modifier = Modifier.weight(1f))

        Box(
            modifier = Modifier.size(270.dp),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val center = Offset(size.width / 2f, size.height / 2f)
                val base = 1.dp.toPx()

                drawCircle(
                    color = NovaRed.copy(alpha = 0.10f),
                    radius = 137.dp.toPx() * orbScale,
                    center = center,
                    style = Stroke(width = base)
                )
                drawCircle(
                    color = NovaPink.copy(alpha = 0.15f),
                    radius = 119.dp.toPx() * orbScale,
                    center = center,
                    style = Stroke(width = 1.5.dp.toPx())
                )
                drawCircle(
                    color = NovaRed.copy(alpha = 0.20f),
                    radius = 101.dp.toPx() * orbScale,
                    center = center,
                    style = Stroke(width = 2.dp.toPx())
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Color(0xFFFF9AA9),
                            NovaRed,
                            Color(0xFF690D27)
                        ),
                        center = center,
                        radius = 88.dp.toPx() * orbScale
                    ),
                    radius = 82.dp.toPx() * orbScale,
                    center = center
                )
                drawCircle(
                    color = Color.White.copy(alpha = 0.18f),
                    radius = 67.dp.toPx() * orbScale,
                    center = center,
                    style = Stroke(width = 1.dp.toPx())
                )
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "N",
                    color = NovaWhite,
                    fontSize = 76.sp,
                    fontWeight = FontWeight.Black
                )
                Text(
                    text = "N O V A",
                    color = NovaWhite.copy(alpha = 0.92f),
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(9.dp))
        Text(
            text = "TAP TO START",
            color = NovaPink,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "Voice assistant connection will be added next",
            color = NovaMuted,
            fontSize = 10.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            NovaOptionCard(
                modifier = Modifier.weight(1f),
                symbol = "◎",
                title = "PROFILE",
                subtitle = "Your identity",
                onClick = onProfileClick
            )
            NovaOptionCard(
                modifier = Modifier.weight(1f),
                symbol = "↻",
                title = "UPDATE",
                subtitle = "App version",
                onClick = onUpdateClick
            )
        }

        Spacer(modifier = Modifier.height(14.dp))
        Text(
            text = "NOVA FURY  •  BUILT FOR YOU",
            color = Color(0xFF5D606B),
            fontSize = 8.sp,
            letterSpacing = 1.4.sp
        )
    }
}

@Composable
private fun NovaOptionCard(
    modifier: Modifier = Modifier,
    symbol: String,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Row(
        modifier = modifier
            .height(72.dp)
            .shadow(10.dp, RoundedCornerShape(18.dp))
            .clip(RoundedCornerShape(18.dp))
            .background(
                Brush.linearGradient(
                    listOf(Color(0xFF27202A), Color(0xFF151720))
                )
            )
            .border(
                1.dp,
                Color.White.copy(alpha = 0.09f),
                RoundedCornerShape(18.dp)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(NovaRed.copy(alpha = 0.14f))
                .border(
                    1.dp,
                    NovaRed.copy(alpha = 0.28f),
                    RoundedCornerShape(12.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = symbol,
                color = NovaPink,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.width(9.dp))

        Column {
            Text(
                text = title,
                color = NovaWhite,
                fontSize = 10.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 0.8.sp
            )
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = subtitle,
                color = NovaMuted,
                fontSize = 9.sp
            )
        }
    }
}

@Composable
private fun NovaProfileScreen(
    name: String,
    details: String,
    onNameChange: (String) -> Unit,
    onDetailsChange: (String) -> Unit,
    onBack: () -> Unit,
    onSave: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(22.dp)
    ) {
        NovaHeader(title = "YOUR PROFILE", onBack = onBack)

        Spacer(modifier = Modifier.height(30.dp))
        Text(
            text = "Let Nova know you",
            color = NovaWhite,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(7.dp))
        Text(
            text = "Add details that help Nova understand your identity and preferences.",
            color = NovaMuted,
            fontSize = 12.sp
        )

        Spacer(modifier = Modifier.height(27.dp))
        NovaFieldLabel(text = "YOUR NAME")
        Spacer(modifier = Modifier.height(9.dp))
        NovaTextInput(
            value = name,
            onValueChange = onNameChange,
            hint = "Enter your name",
            multiline = false
        )

        Spacer(modifier = Modifier.height(20.dp))
        NovaFieldLabel(text = "ABOUT YOU")
        Spacer(modifier = Modifier.height(9.dp))
        NovaTextInput(
            value = details,
            onValueChange = onDetailsChange,
            hint = "Your interests, goals, work, or other details",
            multiline = true
        )

        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "Profile information is currently kept in app memory during this session.",
            color = NovaMuted,
            fontSize = 10.sp
        )

        Spacer(modifier = Modifier.weight(1f))
        NovaActionButton(text = "SAVE PROFILE", onClick = onSave)
    }
}

@Composable
private fun NovaUpdateScreen(onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(22.dp)
    ) {
        NovaHeader(title = "APP UPDATE", onBack = onBack)

        Spacer(modifier = Modifier.height(45.dp))
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(116.dp)
                    .clip(CircleShape)
                    .background(NovaRed.copy(alpha = 0.12f))
                    .border(1.dp, NovaRed.copy(alpha = 0.35f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "↻",
                    color = NovaPink,
                    fontSize = 64.sp,
                    fontWeight = FontWeight.Light
                )
            }
        }

        Spacer(modifier = Modifier.height(25.dp))
        Text(
            text = "Nova Fury",
            modifier = Modifier.fillMaxWidth(),
            color = NovaWhite,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(7.dp))
        Text(
            text = "Current build • Version 1.0",
            modifier = Modifier.fillMaxWidth(),
            color = NovaMuted,
            fontSize = 12.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(28.dp))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(
                    Brush.linearGradient(
                        listOf(Color(0xFF27202A), Color(0xFF151720))
                    )
                )
                .border(
                    1.dp,
                    Color.White.copy(alpha = 0.10f),
                    RoundedCornerShape(20.dp)
                )
                .padding(18.dp)
        ) {
            NovaFieldLabel(text = "UPDATE STATUS")
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Online update checking is not connected yet.",
                color = NovaWhite,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(7.dp))
            Text(
                text = "The update service can be connected in a later development step.",
                color = NovaMuted,
                fontSize = 11.sp
            )
        }

        Spacer(modifier = Modifier.weight(1f))
        NovaActionButton(text = "BACK TO NOVA", onClick = onBack)
    }
}

@Composable
private fun NovaHeader(
    title: String,
    onBack: () -> Unit
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(42.dp)
                .clip(RoundedCornerShape(13.dp))
                .background(NovaSurface)
                .border(
                    1.dp,
                    Color.White.copy(alpha = 0.10f),
                    RoundedCornerShape(13.dp)
                )
                .clickable(onClick = onBack),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "‹",
                color = NovaWhite,
                fontSize = 29.sp
            )
        }

        Spacer(modifier = Modifier.width(14.dp))
        Text(
            text = title,
            color = NovaWhite,
            fontSize = 14.sp,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 1.6.sp
        )
    }
}

@Composable
private fun NovaFieldLabel(text: String) {
    Text(
        text = text,
        color = NovaPink,
        fontSize = 10.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = 1.5.sp
    )
}

@Composable
private fun NovaTextInput(
    value: String,
    onValueChange: (String) -> Unit,
    hint: String,
    multiline: Boolean
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(if (multiline) 138.dp else 54.dp)
            .clip(RoundedCornerShape(15.dp))
            .background(NovaSurface)
            .border(
                1.dp,
                Color.White.copy(alpha = 0.10f),
                RoundedCornerShape(15.dp)
            )
            .padding(15.dp),
        contentAlignment = Alignment.TopStart
    ) {
        if (value.isEmpty()) {
            Text(
                text = hint,
                color = Color(0xFF707582),
                fontSize = 12.sp
            )
        }

        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            textStyle = TextStyle(
                color = NovaWhite,
                fontSize = 13.sp
            ),
            singleLine = !multiline
        )
    }
}

@Composable
private fun NovaActionButton(
    text: String,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(54.dp)
            .shadow(10.dp, RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .background(
                Brush.horizontalGradient(
                    listOf(Color(0xFFFF526D), Color(0xFFB90F32))
                )
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = NovaWhite,
            fontSize = 12.sp,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 1.4.sp
        )
    }
}
