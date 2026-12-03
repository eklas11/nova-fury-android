
package com.nova.assistant

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.*
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import androidx.compose.ui.text.input.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType

private val Red = Color(0xFFFF102D)
private val DeepRed = Color(0xFF8B0018)
private val Black = Color(0xFF050506)
private val Glass = Color(0xFF170B10)
private val SoftWhite = Color(0xFFF5F5FA)

// নিজের ওয়েবসাইটের লিংক এখানে বসাবে
private const val WEBSITE_URL = "https://your-website.com"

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
    var settings by rememberSaveable { mutableStateOf(false) }
    var listening by rememberSaveable { mutableStateOf(false) }

    var name by rememberSaveable { mutableStateOf("") }
    var occupation by rememberSaveable { mutableStateOf("") }
    var interests by rememberSaveable { mutableStateOf("") }
    var personality by rememberSaveable { mutableStateOf("Friendly") }
    var language by rememberSaveable { mutableStateOf("বাংলা + English") }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Red,
            background = Black,
            surface = Glass,
            onPrimary = Color.White,
            onBackground = SoftWhite,
            onSurface = SoftWhite
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color(0xFF100307),
                            Black,
                            Color(0xFF090204)
                        )
                    )
                )
        ) {
            if (settings) {
                SettingsScreen(
                    name = name,
                    onName = { name = it },
                    occupation = occupation,
                    onOccupation = { occupation = it },
                    interests = interests,
                    onInterests = { interests = it },
                    personality = personality,
                    onPersonality = { personality = it },
                    language = language,
                    onLanguage = { language = it },
                    onBack = { settings = false }
                )
            } else {
                HomeScreen(
                    listening = listening,
                    onListen = { listening = !listening },
                    onSettings = { settings = true }
                )
            }
        }
    }
}

// ------------------------------------
// HOME SCREEN
// ------------------------------------

@Composable
fun HomeScreen(
    listening: Boolean,
    onListen: () -> Unit,
    onSettings: () -> Unit
) {
    BoxWithConstraints(
        modifier = Modifier.fillMaxSize()
    ) {
        val small = maxHeight < 700.dp

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 22.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // TOP BAR
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        "♛ NOVA FURY",
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Black,
                        color = SoftWhite
                    )
                    Text(
                        "AI ASSISTANT",
                        fontSize = 10.sp,
                        letterSpacing = 4.sp,
                        color = Red
                    )
                }

                GlassIconButton(
                    symbol = "⚙",
                    onClick = onSettings
                )
            }

            Spacer(Modifier.height(if (small) 12.dp else 32.dp))

            Text(
                "YOUR PERSONAL AI",
                color = Color(0xFFB8A4AA),
                fontSize = 11.sp,
                letterSpacing = 4.sp
            )

            Spacer(Modifier.height(12.dp))

            Text(
                "Hello, I'm NOVA",
                color = Color.White,
                fontSize = 27.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                "Your voice. Your world. Your AI.",
                color = Color(0xFFB7A7AC),
                fontSize = 13.sp
            )

            Spacer(Modifier.weight(0.5f))

            // ANIMATED VOICE ORB
            VoiceOrb(
                listening = listening,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(if (small) 230.dp else 300.dp)
            )

            Spacer(Modifier.height(12.dp))

            Text(
                when {
                    listening -> "LISTENING..."
                    else -> "READY TO LISTEN"
                },
                color = Red,
                fontSize = 12.sp,
                letterSpacing = 4.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(20.dp))

            // VOICE BUTTON
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .clip(RoundedCornerShape(28.dp))
                    .background(
                        Brush.linearGradient(
                            listOf(
                                Color(0xFF31000C),
                                Color(0xFF13070B),
                                Color(0xFF30000C)
                            )
                        )
                    )
                    .border(
                        1.dp,
                        Brush.horizontalGradient(
                            listOf(Red, Color(0xFF65001A), Red)
                        ),
                        RoundedCornerShape(28.dp)
                    )
                    .clickable { onListen() },
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "〽",
                        color = Red,
                        fontSize = 29.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        if (listening) "Listening..." else "Tap to Speak",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        if (listening) "NOVA is ready for your voice"
                        else "NOVA is waiting for you",
                        color = Color(0xFFC3B4BA),
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(Modifier.weight(0.5f))

            // BOTTOM BRANDING
            Text(
                "Your Voice. Your World. Your AI.",
                color = Color(0xFFBDB3B8),
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(Modifier.height(12.dp))

            Box(
                modifier = Modifier
                    .width(65.dp)
                    .height(4.dp)
                    .clip(CircleShape)
                    .background(Red)
            )

            Spacer(Modifier.height(8.dp))
        }
    }
}

// ------------------------------------
// ANIMATED ORB
// ------------------------------------

@Composable
fun VoiceOrb(
    listening: Boolean,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "orb")

    val rotation by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 10000,
                easing = LinearEasing
            )
        ),
        label = "rotation"
    )

    val pulse by infinite.animateFloat(
        initialValue = 0.88f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    Canvas(modifier = modifier) {
        val cx = size.width / 2
        val cy = size.height / 2
        val radius = size.minDimension * 0.30f

        // Outer glow
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    Red.copy(alpha = 0.35f),
                    DeepRed.copy(alpha = 0.15f),
                    Color.Transparent
                ),
                center = Offset(cx, cy),
                radius = radius * 2.3f
            ),
            radius = radius * 2.3f,
            center = Offset(cx, cy)
        )

        // Outer rings
        repeat(4) { index ->
            val r = radius * (1.05f + index * 0.19f) * pulse

            drawCircle(
                color = Red.copy(
                    alpha = 0.75f - index * 0.14f
                ),
                radius = r,
                center = Offset(cx, cy),
                style = Stroke(
                    width = if (index == 0) 3.dp.toPx() else 1.2.dp.toPx()
                )
            )
        }

        // Rotating orbital lines
        repeat(3) { index ->
            rotate(
                degrees = rotation + index * 60f,
                pivot = Offset(cx, cy)
            ) {
                drawOval(
                    color = Color(0xFFFF5369).copy(alpha = 0.8f),
                    topLeft = Offset(
                        cx - radius * 1.35f,
                        cy - radius * 0.55f
                    ),
                    size = androidx.compose.ui.geometry.Size(
                        radius * 2.7f,
                        radius * 1.1f
                    ),
                    style = Stroke(width = 1.5.dp.toPx())
                )
            }
        }

        // Microphone-inspired central glow
        drawCircle(
            brush = Brush.radialGradient(
                listOf(
                    Color(0xFFFF526B),
                    Red,
                    DeepRed
                ),
                center = Offset(cx, cy),
                radius = radius * 0.8f
            ),
            radius = radius * 0.65f,
            center = Offset(cx, cy)
        )

        // Sound wave bars
        val barCount = 31
        for (i in 0 until barCount) {
            val x = cx - radius * 1.25f +
                (i.toFloat() / (barCount - 1)) * radius * 2.5f

            val distance = kotlin.math.abs(i - barCount / 2)
            val base = (1f - distance.toFloat() / 18f).coerceAtLeast(0.15f)

            val wave = if (listening) {
                0.5f + 0.5f * kotlin.math.abs(
                    kotlin.math.sin(i * 0.8f + rotation * 0.05f)
                )
            } else {
                0.65f
            }

            val height = radius * 0.45f * base * wave

            drawLine(
                color = Color(0xFFFFA1AE),
                start = Offset(x, cy - height),
                end = Offset(x, cy + height),
                strokeWidth = 2.dp.toPx(),
                cap = StrokeCap.Round
            )
        }

        // Microphone capsule
        drawRoundRect(
            color = Color.White,
            topLeft = Offset(cx - 9.dp.toPx(), cy - 28.dp.toPx()),
            size = androidx.compose.ui.geometry.Size(
                18.dp.toPx(),
                42.dp.toPx()
            ),
            cornerRadius = androidx.compose.ui.geometry.CornerRadius(
                12.dp.toPx()
            )
        )

        drawArc(
            color = Color.White,
            startAngle = 0f,
            sweepAngle = 180f,
            useCenter = false,
            topLeft = Offset(
                cx - 19.dp.toPx(),
                cy - 2.dp.toPx()
            ),
            size = androidx.compose.ui.geometry.Size(
                38.dp.toPx(),
                40.dp.toPx()
            ),
            style = Stroke(width = 4.dp.toPx())
        )

        drawLine(
            color = Color.White,
            start = Offset(cx, cy + 37.dp.toPx()),
            end = Offset(cx, cy + 46.dp.toPx()),
            strokeWidth = 4.dp.toPx()
        )

        drawLine(
            color = Color.White,
            start = Offset(cx - 12.dp.toPx(), cy + 46.dp.toPx()),
            end = Offset(cx + 12.dp.toPx(), cy + 46.dp.toPx()),
            strokeWidth = 4.dp.toPx()
        )
    }
}

// ------------------------------------
// SETTINGS SCREEN
// ------------------------------------

@Composable
fun SettingsScreen(
    name: String,
    onName: (String) -> Unit,
    occupation: String,
    onOccupation: (String) -> Unit,
    interests: String,
    onInterests: (String) -> Unit,
    personality: String,
    onPersonality: (String) -> Unit,
    language: String,
    onLanguage: (String) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 18.dp, vertical = 15.dp)
    ) {

        // HEADER
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            GlassIconButton("‹", onBack)

            Text(
                "SETTINGS",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            GlassIconButton("⌂", onBack)
        }

        Spacer(Modifier.height(24.dp))

        // PROFILE CARD
        GlassPanel {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(75.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                listOf(Red, Color(0xFF250014))
                            )
                        )
                        .border(2.dp, Red, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "NF",
                        color = Color.White,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Black
                    )
                }

                Spacer(Modifier.width(16.dp))

                Column {
                    Text(
                        "User Profile",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Personalize NOVA",
                        color = Color.LightGray,
                        fontSize = 13.sp
                    )
                }
            }
        }

        Spacer(Modifier.height(25.dp))

        SectionTitle("♟", "Personal Information")

        Spacer(Modifier.height(12.dp))

        NovaInput(
            value = name,
            onValueChange = onName,
            placeholder = "Your Name (Optional)"
        )

        Spacer(Modifier.height(10.dp))

        NovaInput(
            value = occupation,
            onValueChange = onOccupation,
            placeholder = "What do you do? (Optional)"
        )

        Spacer(Modifier.height(10.dp))

        NovaInput(
            value = interests,
            onValueChange = onInterests,
            placeholder = "Your Interests & Preferences (Optional)",
            singleLine = false
        )

        Spacer(Modifier.height(25.dp))

        SectionTitle("✦", "AI Personality")

        Spacer(Modifier.height(12.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(7.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            listOf(
                "Friendly",
                "Professional",
                "Emotional",
                "Funny"
            ).forEach { item ->
                PersonalityChip(
                    text = item,
                    selected = personality == item,
                    onClick = { onPersonality(item) },
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Spacer(Modifier.height(25.dp))

        SectionTitle("◎", "Language")

        Spacer(Modifier.height(12.dp))

        Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
            listOf(
                "বাংলা",
                "English",
                "বাংলা + English"
            ).forEach { item ->
                PersonalityChip(
                    text = item,
                    selected = language == item,
                    onClick = { onLanguage(item) },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        Spacer(Modifier.height(25.dp))

        SectionTitle("✧", "NOVA FURY")

        Spacer(Modifier.height(12.dp))

        ActionCard(
            icon = "◎",
            title = "Website",
            subtitle = "Visit Our Website",
            onClick = {
                try {
                    context.startActivity(
                        Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse(WEBSITE_URL)
                        )
                    )
                } catch (_: Exception) {}
            }
        )

        Spacer(Modifier.height(9.dp))

        ActionCard(
            icon = "↓",
            title = "Download Latest Version",
            subtitle = "Get the newest update",
            onClick = {
                try {
                    context.startActivity(
                        Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse(WEBSITE_URL)
                        )
                    )
                } catch (_: Exception) {}
            }
        )

        Spacer(Modifier.height(9.dp))

        ActionCard(
            icon = "ⓘ",
            title = "About NOVA FURY",
            subtitle = "Your Personal AI Assistant",
            onClick = {
                // About screen will be connected later
            }
        )

        Spacer(Modifier.height(25.dp))

        Text(
            "♛ NOVA FURY",
            modifier = Modifier.fillMaxWidth(),
            color = Red,
            fontSize = 21.sp,
            fontWeight = FontWeight.Black,
            textAlign = TextAlign.Center
        )

        Text(
            "Smarter. Stronger. Closer to You.",
            modifier = Modifier.fillMaxWidth(),
            color = Color.LightGray,
            fontSize = 11.sp,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(25.dp))
    }
}

// ------------------------------------
// REUSABLE COMPONENTS
// ------------------------------------

@Composable
fun GlassPanel(content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(
                Brush.linearGradient(
                    listOf(
                        Color(0xFF270710),
                        Color(0xFF11070B),
                        Color(0xFF260711)
                    )
                )
            )
            .border(
                1.dp,
                Color(0xFF8D182E),
                RoundedCornerShape(24.dp)
            )
            .padding(18.dp),
        content = content
    )
}

@Composable
fun GlassIconButton(
    symbol: String,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(48.dp)
            .clip(CircleShape)
            .background(Color(0xFF210811))
            .border(1.dp, Red.copy(alpha = 0.8f), CircleShape)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            symbol,
            color = Color.White,
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun SectionTitle(
    icon: String,
    title: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            icon,
            color = Red,
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.width(12.dp))
        Text(
            title,
            color = Color.White,
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun NovaInput(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    singleLine: Boolean = true
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        placeholder = {
            Text(
                placeholder,
                color = Color(0xFF9D8F96),
                fontSize = 13.sp
            )
        },
        singleLine = singleLine,
        minLines = if (singleLine) 1 else 2,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Red,
            unfocusedBorderColor = Color(0xFF642033),
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,
            cursorColor = Red,
            focusedContainerColor = Color(0xFF14080D),
            unfocusedContainerColor = Color(0xFF14080D)
        ),
        shape = RoundedCornerShape(18.dp)
    )
}

@Composable
fun PersonalityChip(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(
                if (selected) {
                    Brush.linearGradient(
                        listOf(Red, DeepRed)
                    )
                } else {
                    Brush.linearGradient(
                        listOf(
                            Color(0xFF210C14),
                            Color(0xFF10090C)
                        )
                    )
                }
            )
            .border(
                1.dp,
                if (selected) Red else Color(0xFF51202E),
                RoundedCornerShape(16.dp)
            )
            .clickable { onClick() }
            .padding(horizontal = 6.dp, vertical = 14.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text,
            color = Color.White,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun ActionCard(
    icon: String,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(19.dp))
            .background(
                Brush.horizontalGradient(
                    listOf(
                        Color(0xFF220B13),
                        Color(0xFF10090D),
                        Color(0xFF220B13)
                    )
                )
            )
            .border(
                1.dp,
                Color(0xFF7D1B30),
                RoundedCornerShape(19.dp)
            )
            .clickable { onClick() }
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(Color(0xFF2B0913))
                .border(1.dp, Red.copy(alpha = 0.7f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                icon,
                color = Color.White,
                fontSize = 25.sp
            )
        }

        Spacer(Modifier.width(14.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                title,
                color = Color.White,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                subtitle,
                color = Color(0xFFBBAEB3),
                fontSize = 11.sp
            )
        }

        Text(
            "›",
            color = Color.White,
            fontSize = 29.sp
        )
    }
}
