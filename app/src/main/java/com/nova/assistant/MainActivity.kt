package com.nova.assistant

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.LinearEasing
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
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.PI
import kotlin.math.sin

private val Black = Color(0xFF050506)
private val DeepBlack = Color(0xFF0B080A)
private val Red = Color(0xFFFF243D)
private val HotRed = Color(0xFFFF5265)
private val Muted = Color(0xFFB9AEB2)
private val White = Color(0xFFF8F5F6)
private const val APP_VERSION = "1.0"
private const val PREFS_NAME = "nova_fury_profile"

class MainActivity : ComponentActivity() {
    @Suppress("DEPRECATION")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(5, 5, 6)
        window.navigationBarColor = android.graphics.Color.rgb(5, 5, 6)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(
                background = Black,
                surface = DeepBlack,
                primary = Red,
                onPrimary = White,
                onBackground = White,
                onSurface = White
            )) {
                NovaFuryApp()
            }
        }
    }
}

private enum class NovaPage { HOME, VOICE, PROFILE, UPDATE }

@Composable
private fun NovaFuryApp() {
    var pageName by rememberSaveable { mutableStateOf(NovaPage.HOME.name) }
    val page = runCatching { NovaPage.valueOf(pageName) }.getOrDefault(NovaPage.HOME)

    Box(modifier = Modifier.fillMaxSize().background(Black)) {
        LiquidBackground()
        when (page) {
            NovaPage.HOME -> HomeScreen(
                onVoice = { pageName = NovaPage.VOICE.name },
                onProfile = { pageName = NovaPage.PROFILE.name },
                onUpdate = { pageName = NovaPage.UPDATE.name }
            )
            NovaPage.VOICE -> VoiceScreen(onBack = { pageName = NovaPage.HOME.name })
            NovaPage.PROFILE -> ProfileScreen(onBack = { pageName = NovaPage.HOME.name })
            NovaPage.UPDATE -> UpdateScreen(onBack = { pageName = NovaPage.HOME.name })
        }
    }
}

@Composable
private fun LiquidBackground() {
    val transition = rememberInfiniteTransition(label = "liquid-background")
    val phase by transition.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI.toFloat()),
        animationSpec = infiniteRepeatable(tween(12000, easing = LinearEasing)),
        label = "background-phase"
    )
    Canvas(modifier = Modifier.fillMaxSize()) {
        drawRect(Brush.verticalGradient(listOf(Color(0xFF080607), Black, Color(0xFF100407))))
        drawCircle(
            brush = Brush.radialGradient(listOf(Color(0x55FF1533), Color(0x00FF1533))),
            radius = size.width * 0.72f,
            center = Offset(size.width * 0.86f, size.height * 0.34f)
        )
        drawCircle(
            brush = Brush.radialGradient(listOf(Color(0x33B00022), Color(0x00B00022))),
            radius = size.width * 0.72f,
            center = Offset(size.width * 0.05f, size.height * 0.83f)
        )
        repeat(4) { layer ->
            val path = Path()
            val step = 7f
            var x = 0f
            while (x <= size.width + step) {
                val progress = x / size.width.coerceAtLeast(1f)
                val y = size.height * (0.70f + layer * 0.055f) +
                    sin(progress * 2.2f * PI.toFloat() + phase + layer * 0.9f) * (13f + layer * 5f)
                if (x == 0f) path.moveTo(x, y) else path.lineTo(x, y)
                x += step
            }
            drawPath(path, Red.copy(alpha = 0.12f + layer * 0.025f), style = Stroke(width = 1.2f + layer * 0.45f))
        }
    }
}

@Composable
private fun HomeScreen(
    onVoice: () -> Unit,
    onProfile: () -> Unit,
    onUpdate: () -> Unit
) {
    BoxWithConstraints(
        modifier = Modifier.fillMaxSize()
            .padding(WindowInsets.statusBars.asPaddingValues())
            .padding(WindowInsets.navigationBars.asPaddingValues())
    ) {
        val compact = maxHeight < 690.dp
        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 18.dp, vertical = if (compact) 7.dp else 11.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            BrandHeader(compact = compact)
            Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                CyberAvatar(modifier = Modifier.fillMaxSize())
                Column(
                    modifier = Modifier.align(Alignment.CenterStart).width(if (compact) 142.dp else 156.dp)
                        .padding(start = 2.dp),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("Hello!", color = White, fontSize = if (compact) 29.sp else 33.sp, fontWeight = FontWeight.ExtraBold)
                    Spacer(Modifier.height(5.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("I'm ", color = White, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                        Text("Nova", color = Red, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
                    }
                    Spacer(Modifier.height(7.dp))
                    Text("Your personal AI assistant", color = Muted, fontSize = 12.sp, lineHeight = 17.sp)
                    Text("Always here for you.", color = Muted, fontSize = 12.sp, lineHeight = 17.sp)
                    Spacer(Modifier.height(12.dp))
                    StatusPill()
                }
            }
            VoiceOrb(
                modifier = Modifier.fillMaxWidth().height(if (compact) 142.dp else 166.dp),
                orbSize = if (compact) 96.dp else 120.dp,
                title = "Tap to Talk",
                subtitle = "Speak directly with Nova",
                onClick = onVoice
            )
            Spacer(Modifier.height(if (compact) 8.dp else 12.dp))
            Row(
                modifier = Modifier.fillMaxWidth().height(if (compact) 82.dp else 96.dp),
                horizontalArrangement = Arrangement.spacedBy(11.dp)
            ) {
                SmallOptionCard(
                    modifier = Modifier.weight(1f).fillMaxSize(),
                    kind = IconKind.PROFILE,
                    title = "Profile",
                    subtitle = "About Me",
                    onClick = onProfile
                )
                SmallOptionCard(
                    modifier = Modifier.weight(1f).fillMaxSize(),
                    kind = IconKind.UPDATE,
                    title = "Update",
                    subtitle = "Latest Version",
                    onClick = onUpdate
                )
            }
            Spacer(Modifier.height(if (compact) 7.dp else 10.dp))
            Text("NOVA FURY  •  v$APP_VERSION", color = Color(0xFF8E777D), fontSize = 10.sp, letterSpacing = 2.sp)
        }
    }
}

@Composable
private fun BrandHeader(compact: Boolean) {
    Row(
        modifier = Modifier.fillMaxWidth().height(if (compact) 54.dp else 62.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        NovaLogo(modifier = Modifier.size(if (compact) 47.dp else 53.dp))
        Spacer(Modifier.width(11.dp))
        Column(verticalArrangement = Arrangement.Center) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Nova ", color = White, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
                Text("Fury", color = Red, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
            }
            Text("AI ASSISTANT", color = Muted, fontSize = 9.sp, letterSpacing = 2.2.sp)
        }
        Spacer(Modifier.weight(1f))
        Box(
            modifier = Modifier.clip(CircleShape)
                .background(Brush.linearGradient(listOf(Color(0x553A171D), Color(0xAA10080A))))
                .border(1.dp, Color(0x88FF5265), CircleShape)
                .padding(horizontal = 11.dp, vertical = 7.dp)
        ) {
            Text("PERSONAL AI", color = Color(0xFFFFA4AE), fontSize = 8.sp, letterSpacing = 1.1.sp)
        }
    }
}

@Composable
private fun NovaLogo(modifier: Modifier = Modifier) {
    Box(modifier = modifier.clip(RoundedCornerShape(16.dp))
        .background(Brush.linearGradient(listOf(Color(0xFF310A12), Color(0xFF080708), Color(0xFF21060C))))
        .border(1.dp, Color(0xAAFF4058), RoundedCornerShape(16.dp)), contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize().padding(7.dp)) {
            val p = Path().apply {
                moveTo(size.width * 0.15f, size.height * 0.78f)
                lineTo(size.width * 0.42f, size.height * 0.18f)
                lineTo(size.width * 0.57f, size.height * 0.18f)
                lineTo(size.width * 0.82f, size.height * 0.78f)
                lineTo(size.width * 0.66f, size.height * 0.78f)
                lineTo(size.width * 0.49f, size.height * 0.38f)
                lineTo(size.width * 0.30f, size.height * 0.78f)
                close()
            }
            drawPath(p, Brush.linearGradient(listOf(White, Red)))
            drawCircle(Red, radius = size.minDimension * 0.045f, center = Offset(size.width * 0.82f, size.height * 0.18f))
        }
    }
}

@Composable
private fun StatusPill() {
    Row(
        modifier = Modifier.clip(CircleShape)
            .background(Color(0x8830161C))
            .border(1.dp, Color(0x66FF5265), CircleShape)
            .padding(horizontal = 10.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(6.dp).background(Color(0xFF66E69A), CircleShape))
        Spacer(Modifier.width(7.dp))
        Text("READY TO HELP", color = Color(0xFFE8DDE0), fontSize = 8.sp, letterSpacing = 0.8.sp)
    }
}

@Composable
private fun CyberAvatar(modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition(label = "avatar-glow")
    val pulse by transition.animateFloat(0.72f, 1f, infiniteRepeatable(tween(1900), RepeatMode.Reverse), label = "avatar-pulse")
    Canvas(modifier = modifier) {
        val cx = size.width * 0.70f
        val cy = size.height * 0.47f
        val unit = size.minDimension
        drawCircle(Red.copy(alpha = 0.13f * pulse), radius = unit * 0.48f, center = Offset(cx, cy))
        drawCircle(Color(0x77FF1E3D), radius = unit * 0.39f, center = Offset(cx, cy), style = Stroke(width = 2.1f))
        drawCircle(Color(0x44FF7A88), radius = unit * 0.43f, center = Offset(cx, cy), style = Stroke(width = 1f))

        // Jacket and shoulders
        val body = Path().apply {
            moveTo(cx - unit * 0.36f, size.height * 0.98f)
            quadraticTo(cx - unit * 0.40f, size.height * 0.73f, cx - unit * 0.17f, size.height * 0.66f)
            lineTo(cx + unit * 0.18f, size.height * 0.63f)
            quadraticTo(cx + unit * 0.44f, size.height * 0.72f, cx + unit * 0.43f, size.height)
            close()
        }
        drawPath(body, Brush.linearGradient(listOf(Color(0xFF343035), Color(0xFF09080A), Color(0xFF1D090E)), Offset(cx - unit * .4f, 0f), Offset(cx + unit * .4f, size.height)))
        drawPath(body, Red.copy(alpha = 0.48f), style = Stroke(width = 2.2f))

        // Face
        drawOval(Color(0xFFE0B4AA), topLeft = Offset(cx - unit * 0.20f, cy - unit * 0.28f), size = Size(unit * 0.39f, unit * 0.48f))
        drawOval(Color(0xFF1A1115), topLeft = Offset(cx - unit * 0.22f, cy - unit * 0.34f), size = Size(unit * 0.43f, unit * 0.25f))

        // Spiky hair silhouette
        val hair = Path().apply {
            moveTo(cx - unit * .24f, cy - unit * .12f)
            lineTo(cx - unit * .36f, cy - unit * .30f)
            lineTo(cx - unit * .23f, cy - unit * .28f)
            lineTo(cx - unit * .30f, cy - unit * .43f)
            lineTo(cx - unit * .10f, cy - unit * .35f)
            lineTo(cx - unit * .02f, cy - unit * .49f)
            lineTo(cx + unit * .08f, cy - unit * .35f)
            lineTo(cx + unit * .25f, cy - unit * .43f)
            lineTo(cx + unit * .22f, cy - unit * .27f)
            lineTo(cx + unit * .37f, cy - unit * .29f)
            lineTo(cx + unit * .23f, cy - unit * .09f)
            lineTo(cx + unit * .15f, cy - unit * .05f)
            lineTo(cx - unit * .16f, cy - unit * .05f)
            close()
        }
        drawPath(hair, Brush.linearGradient(listOf(Color(0xFF292329), Color(0xFF050506), Color(0xFF5C1522))))
        drawPath(hair, Red.copy(alpha = 0.75f), style = Stroke(width = 2f))

        // Eyes and mask
        drawLine(Red, Offset(cx - unit * .14f, cy + unit * .02f), Offset(cx - unit * .04f, cy + unit * .04f), 3f, cap = StrokeCap.Round)
        drawLine(Red, Offset(cx + unit * .07f, cy + unit * .04f), Offset(cx + unit * .17f, cy + unit * .02f), 3f, cap = StrokeCap.Round)
        val mask = Path().apply {
            moveTo(cx - unit * .21f, cy + unit * .10f)
            lineTo(cx + unit * .23f, cy + unit * .10f)
            lineTo(cx + unit * .13f, cy + unit * .27f)
            lineTo(cx - unit * .12f, cy + unit * .25f)
            close()
        }
        drawPath(mask, Color(0xFF08080B))
        drawLine(Red, Offset(cx - unit * .06f, cy + unit * .20f), Offset(cx + unit * .06f, cy + unit * .20f), 2.5f, cap = StrokeCap.Round)
        // Red highlights on the jacket
        drawLine(Red.copy(alpha = .9f), Offset(cx + unit * .22f, size.height * .77f), Offset(cx + unit * .31f, size.height * .91f), 3f, cap = StrokeCap.Round)
    }
}

@Composable
private fun VoiceOrb(
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String,
    active: Boolean = false,
    orbSize: Dp = 126.dp,
    onClick: () -> Unit
) {
    val transition = rememberInfiniteTransition(label = "voice-orb")
    val pulse by transition.animateFloat(0.92f, 1.06f, infiniteRepeatable(tween(1100), RepeatMode.Reverse), label = "orb-pulse")
    val wave by transition.animateFloat(0f, (2f * PI.toFloat()), infiniteRepeatable(tween(1700, easing = LinearEasing)), label = "orb-wave")
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Box(
            modifier = Modifier.size(orbSize)
                .clickable(onClick = onClick),
            contentAlignment = Alignment.Center
        ) {
            Canvas(Modifier.fillMaxSize()) {
                val c = Offset(size.width / 2f, size.height / 2f)
                val radius = size.minDimension * 0.39f * pulse
                drawCircle(Color(0x44FF1836), radius = radius * 1.55f, center = c)
                drawCircle(Color(0xFF19080D), radius = radius * 1.28f, center = c)
                drawCircle(Brush.radialGradient(listOf(Color(0xFF5B101E), Color(0xFF16090D), Color(0xFF050506)), c, radius * 1.28f), radius = radius * 1.28f, center = c)
                drawCircle(Color(0xFFFF6477).copy(alpha = .8f), radius = radius * 1.28f, center = c, style = Stroke(width = 2.4f))
                drawCircle(Color(0x77FF243D), radius = radius * 1.43f, center = c, style = Stroke(width = 1.1f))
                // Voice-wave lines around the orb
                for (i in 0 until 17) {
                    val dx = (i - 8) / 8f
                    val height = (7f + (1f - kotlin.math.abs(dx)) * 22f) * (0.55f + 0.45f * kotlin.math.abs(sin(wave + i * .42f)))
                    val xLeft = size.width * .05f + i * size.width * .025f
                    val xRight = size.width * .95f - i * size.width * .025f
                    if (i < 7) {
                        drawLine(Red.copy(alpha = .7f), Offset(xLeft, c.y), Offset(xLeft, c.y - height), 1.6f, cap = StrokeCap.Round)
                        drawLine(Red.copy(alpha = .7f), Offset(xLeft, c.y), Offset(xLeft, c.y + height), 1.6f, cap = StrokeCap.Round)
                        drawLine(Red.copy(alpha = .7f), Offset(xRight, c.y), Offset(xRight, c.y - height), 1.6f, cap = StrokeCap.Round)
                        drawLine(Red.copy(alpha = .7f), Offset(xRight, c.y), Offset(xRight, c.y + height), 1.6f, cap = StrokeCap.Round)
                    }
                }
                // Microphone glyph
                val micW = size.width * .15f
                val micH = size.height * .28f
                drawRoundRect(Brush.verticalGradient(listOf(White, HotRed, Red)), Offset(c.x - micW / 2f, c.y - micH * .58f), Size(micW, micH), androidx.compose.ui.geometry.CornerRadius(micW / 2f))
                drawArc(Red, 0f, 180f, false, topLeft = Offset(c.x - micW * .78f, c.y - micH * .13f), size = Size(micW * 1.56f, micH * 1.12f), style = Stroke(width = 3f, cap = StrokeCap.Round))
                drawLine(Red, Offset(c.x, c.y + micH * .43f), Offset(c.x, c.y + micH * .72f), 3f, cap = StrokeCap.Round)
                drawLine(Red, Offset(c.x - micW * .48f, c.y + micH * .72f), Offset(c.x + micW * .48f, c.y + micH * .72f), 3f, cap = StrokeCap.Round)
            }
        }
        Spacer(Modifier.height(2.dp))
        Text(title, color = White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text(subtitle, color = Muted, fontSize = 10.sp)
    }
}

private enum class IconKind { PROFILE, UPDATE }

@Composable
private 
