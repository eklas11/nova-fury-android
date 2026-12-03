
package com.nova.assistant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.*
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import kotlin.math.abs
import kotlin.math.sin

private val Background = Color(0xFF070916)
private val Cyan = Color(0xFF65E5FF)
private val Purple = Color(0xFF8872FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(7, 9, 22)
        window.navigationBarColor = android.graphics.Color.rgb(7, 9, 22)
        setContent { NovaApp() }
    }
}

@Composable
fun NovaApp() {
    var mode by remember { mutableStateOf("READY") }

    val transition = rememberInfiniteTransition(label = "nova")
    val pulse by transition.animateFloat(
        0.94f, 1.06f,
        infiniteRepeatable(tween(1800), RepeatMode.Reverse),
        label = "pulse"
    )
    val rotation by transition.animateFloat(
        0f, 360f,
        infiniteRepeatable(tween(18000, easing = LinearEasing)),
        label = "rotation"
    )

    Box(
        Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF070916),
                        Color(0xFF111735),
                        Color(0xFF090C20)
                    )
                )
            )
    ) {
        Canvas(Modifier.fillMaxSize()) {
            drawCircle(
                Brush.radialGradient(
                    listOf(Color(0x333C5BFF), Color.Transparent)
                ),
                radius = size.width * 0.7f,
                center = Offset(size.width * 0.5f, size.height * 0.35f)
            )
            drawCircle(
                Brush.radialGradient(
                    listOf(Color(0x2234DFFF), Color.Transparent)
                ),
                radius = size.width * 0.6f,
                center = Offset(size.width * 0.1f, size.height * 0.8f)
            )
        }

        Column(
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(22.dp))

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            "NOVA",
                            color = Color.White,
                            fontSize = 27.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 5.sp
                        )
                        Spacer(Modifier.width(7.dp))
                        Text("✦", color = Cyan, fontSize = 20.sp)
                    }
                    Text(
                        "INTELLIGENT PERSONAL ASSISTANT",
                        color = Color(0xFF8593BA),
                        fontSize = 8.sp,
                        letterSpacing = 2.sp
                    )
                }

                GlassIcon("⚙")
            }

            Spacer(Modifier.height(36.dp))

            Text(
                "YOUR WORLD,",
                color = Color(0xFF8E9ABF),
                fontSize = 13.sp,
                letterSpacing = 4.sp
            )
            Text(
                "ONE VOICE AWAY.",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )

            Spacer(Modifier.height(26.dp))

            Box(
                Modifier
                    .size(285.dp)
                    .graphicsLayer {
                        scaleX = pulse
                        scaleY = pulse
                    },
                contentAlignment = Alignment.Center
            ) {
                Box(
                    Modifier
                        .size(275.dp)
                        .rotate(rotation)
                        .border(
                            1.dp,
                            Brush.sweepGradient(
                                listOf(
                                    Cyan,
                                    Color.Transparent,
                                    Purple,
                                    Color.Transparent,
                                    Cyan
                                )
                            ),
                            CircleShape
                        )
                )

                Box(
                    Modifier
                        .size(235.dp)
                        .border(
                            1.dp,
                            Color.White.copy(alpha = 0.13f),
                            CircleShape
                        )
                )

                Box(
                    Modifier
                        .size(195.dp)
                        .background(
                            Brush.radialGradient(
                                listOf(
                                    Color(0xFF9AF3FF),
                                    Color(0xFF686CFF),
                                    Color(0xFF25275B),
                                    Color(0xFF10152E)
                                )
                            ),
                            CircleShape
                        )
                        .border(
                            2.dp,
                            Color.White.copy(alpha = 0.35f),
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            "N",
                            fontSize = 94.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White,
                            style = androidx.compose.ui.text.TextStyle(
                                shadow = androidx.compose.ui.graphics.Shadow(
                                    color = Cyan,
                                    blurRadius = 30f
                                )
                            )
                        )
                        Text(
                            "NOVA AI",
                            fontSize = 9.sp,
                            color = Color.White.copy(alpha = 0.8f),
                            letterSpacing = 4.sp
                        )
                    }
                }

                Box(
                    Modifier
                        .align(Alignment.TopEnd)
                        .size(17.dp)
                        .background(Cyan, CircleShape)
                        .border(3.dp, Background, CircleShape)
                )
            }

            Spacer(Modifier.height(14.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Box(
                    Modifier
                        .size(7.dp)
                        .background(Cyan, CircleShape)
                )
                Spacer(Modifier.width(9.dp))
                Text(
                    when (mode) {
                        "LISTENING" -> "LISTENING TO YOU"
                        "THINKING" -> "THINKING..."
                        else -> "SYSTEM READY"
                    },
                    color = Cyan,
                    fontSize = 10.sp,
                    letterSpacing = 3.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(20.dp))

            GlassPanel {
                Text(
                    "LIVE AUDIO VISUALIZER",
                    color = Color(0xFF94A4CA),
                    fontSize = 9.sp,
                    letterSpacing = 2.sp
                )
                Spacer(Modifier.height(12.dp))
                NovaWave(mode == "LISTENING")
            }

            Spacer(Modifier.height(22.dp))

            GlassPanel {
                Text(
                    "HOW CAN I HELP YOU?",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(Modifier.height(7.dp))
                Text(
                    "Speak naturally. Nova is ready.",
                    color = Color(0xFF9BA8C9),
                    fontSize = 12.sp
                )

                Spacer(Modifier.height(22.dp))

                Box(
                    Modifier
                        .size(86.dp)
                        .background(
                            Brush.linearGradient(
                                listOf(Cyan, Color(0xFF6372FF), Purple)
                            ),
                            CircleShape
                        )
                        .padding(2.dp)
                        .background(Color(0xFF171D42), CircleShape)
                        .clickable {
                            mode = if (mode == "LISTENING") "READY" else "LISTENING"
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text("🎙", fontSize = 34.sp)
                }

                Spacer(Modifier.height(13.dp))

                Text(
                    if (mode == "LISTENING") "TAP TO STOP" else "TAP TO SPEAK",
                    color = Cyan,
                    fontSize = 10.sp,
                    letterSpacing = 3.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(18.dp))

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                FeatureCard("◷", "REMINDERS", Modifier.weight(1f))
                FeatureCard("⌘", "APPS", Modifier.weight(1f))
                FeatureCard("✉", "MESSAGES", Modifier.weight(1f))
            }

            Spacer(Modifier.height(22.dp))

            Text(
                "DESIGNED FOR YOUR WORLD  •  NOVA AI",
                color = Color(0xFF566487),
                fontSize = 8.sp,
                letterSpacing = 2.sp,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(25.dp))
        }
    }
}

@Composable
fun GlassPanel(content: @Composable ColumnScope.() -> Unit) {
    Column(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(27.dp))
            .background(
                Brush.linearGradient(
                    listOf(
                        Color.White.copy(alpha = 0.105f),
                        Color.White.copy(alpha = 0.035f)
                    )
                )
            )
            .border(
                1.dp,
                Brush.linearGradient(
                    listOf(
                        Color.White.copy(alpha = 0.27f),
                        Color(0xFF7B8BFF).copy(alpha = 0.12f)
                    )
                ),
                RoundedCornerShape(27.dp)
            )
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        content = content
    )
}

@Composable
fun GlassIcon(symbol: String) {
    Box(
        Modifier
            .size(43.dp)
            .clip(CircleShape)
            .background(Color.White.copy(alpha = 0.07f))
            .border(1.dp, Color.White.copy(alpha = 0.17f), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text(symbol, color = Color.White, fontSize = 19.sp)
    }
}

@Composable
fun FeatureCard(icon: String, title: String, modifier: Modifier) {
    Column(
        modifier
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White.copy(alpha = 0.055f))
            .border(
                1.dp,
                Color.White.copy(alpha = 0.12f),
                RoundedCornerShape(18.dp)
            )
            .padding(vertical = 17.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(icon, color = Cyan, fontSize = 22.sp)
        Spacer(Modifier.height(8.dp))
        Text(
            title,
            color = Color(0xFFB6C3E2),
            fontSize = 8.sp,
            letterSpacing = 1.sp
        )
    }
}

@Composable
fun NovaWave(active: Boolean) {
    val transition = rememberInfiniteTransition(label = "audio")
    val phase by transition.animateFloat(
        0f,
        6.28f,
        infiniteRepeatable(
            tween(if (active) 350 else 1100, easing = LinearEasing)
        ),
        label = "phase"
    )

    Canvas(
        Modifier
            .fillMaxWidth()
            .height(47.dp)
    ) {
        val count = 37
        val gap = 5.dp.toPx()
        val width = (size.width - gap * (count - 1)) / count

        for (i in 0 until count) {
            val wave = abs(sin(i * 0.5 + phase)).toFloat()
            val max = if (active) 38f else 17f
            val h = (6f + wave * max).dp.toPx()
            val x = i * (width + gap)

            drawLine(
                Brush.verticalGradient(
                    listOf(Cyan, Purple)
                ),
                Offset(x + width / 2, (size.height - h) / 2),
                Offset(x + width / 2, (size.height + h) / 2),
                width,
                cap = StrokeCap.Round
            )
        }
    }
}
