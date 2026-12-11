package lk.thomians.scoredemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF0A1021)
private val Panel = Color(0xFF171F35)
private val Muted = Color(0xFF9DAAC3)
private val Gold = Color(0xFFFFCE71)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { ScoreScreen() } }
    }
}

@Composable
private fun ScoreScreen() {
    var runs by rememberSaveable { mutableIntStateOf(0) }
    var wickets by rememberSaveable { mutableIntStateOf(0) }
    var balls by rememberSaveable { mutableIntStateOf(0) }
    var resetDialog by remember { mutableStateOf(false) }
    // This is intentionally a simple counter, not ball-by-ball cricket scoring.
    val rate = if (balls == 0) "0.00" else String.format(java.util.Locale.US, "%.2f", runs * 6.0 / balls)

    Column(
        modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF1D2941), Navy, Navy)))
            .safeDrawingPadding().verticalScroll(rememberScrollState()).padding(horizontal = 22.dp, vertical = 20.dp)
    ) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(43.dp).background(Gold, RoundedCornerShape(14.dp)), contentAlignment = Alignment.Center) {
                    Text("T", color = Navy, fontWeight = FontWeight.Black, fontSize = 23.sp)
                }
                Spacer(Modifier.width(11.dp))
                Column {
                    Text("THOMIANS' MEDIA", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.sp)
                    Text("MATCH DAY  /  DEMO", color = Muted, fontSize = 10.sp, letterSpacing = 1.2.sp)
                }
            }
            Text("DEMO", color = Gold, fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.border(1.dp, Gold.copy(alpha = .45f), CircleShape).padding(horizontal = 12.dp, vertical = 6.dp))
        }
        Spacer(Modifier.height(30.dp))
        Text("THE GAME, LIVE.", color = Gold, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.2.sp)
        Spacer(Modifier.height(6.dp))
        Text("Match centre", color = Color.White, fontSize = 31.sp, fontWeight = FontWeight.Bold)
        Text("A little demo for the big match.", color = Muted, fontSize = 14.sp)
        Spacer(Modifier.height(23.dp))
        Column(Modifier.fillMaxWidth().background(Brush.linearGradient(listOf(Color(0xFF263652), Color(0xFF18243A))), RoundedCornerShape(24.dp)).border(1.dp, Color.White.copy(alpha = .08f), RoundedCornerShape(24.dp)).padding(22.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("●  SCORE PREVIEW", color = Gold, fontWeight = FontWeight.Bold, fontSize = 10.sp, letterSpacing = 1.2.sp)
                Text("LOCAL ONLY", color = Muted, fontSize = 10.sp, letterSpacing = 1.sp)
            }
            Spacer(Modifier.height(22.dp))
            Text("ST. THOMAS' COLLEGE", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp, letterSpacing = .7.sp)
            Text("MATALE", color = Muted, fontSize = 11.sp, letterSpacing = 1.3.sp)
            Spacer(Modifier.height(13.dp))
            Row(verticalAlignment = Alignment.Bottom) {
                Text("$runs", color = Color.White, fontSize = 57.sp, lineHeight = 60.sp, fontWeight = FontWeight.Black)
                Text(" / $wickets", color = Gold, fontSize = 32.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 5.dp))
            }
            Spacer(Modifier.height(16.dp))
            HorizontalDivider(color = Color.White.copy(alpha = .1f))
            Spacer(Modifier.height(16.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Stat("OVERS", "${balls / 6}.${balls % 6}")
                Stat("RUN RATE", rate)
                Stat("STATUS", "DEMO")
            }
        }
        Spacer(Modifier.height(26.dp))
        Text("Score controls", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(4.dp))
        Text("Tap to change the score on this device.", color = Muted, fontSize = 13.sp)
        Spacer(Modifier.height(16.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(9.dp)) {
            listOf(1, 2, 4, 6).forEach { value ->
                Button(onClick = { runs += value }, modifier = Modifier.weight(1f).height(56.dp), shape = RoundedCornerShape(15.dp), contentPadding = PaddingValues(0.dp), colors = ButtonDefaults.buttonColors(containerColor = if (value == 6) Gold else Panel, contentColor = if (value == 6) Navy else Color.White)) {
                    Text("+$value", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
        Spacer(Modifier.height(10.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(9.dp)) {
            OutlinedButton(onClick = { balls++ }, modifier = Modifier.weight(1f).height(52.dp), shape = RoundedCornerShape(15.dp), colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)) { Text("+ 1 BALL") }
            OutlinedButton(onClick = { if (wickets < 10) wickets++ }, enabled = wickets < 10, modifier = Modifier.weight(1f).height(52.dp), shape = RoundedCornerShape(15.dp), colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFFF9D9D))) { Text("+ WICKET") }
        }
        Spacer(Modifier.height(9.dp))
        Text("Runs, balls and wickets are separate counters in this demo.", color = Muted, fontSize = 11.sp)
        Spacer(Modifier.height(22.dp))
        TextButton(onClick = { resetDialog = true }, modifier = Modifier.fillMaxWidth()) { Text("RESET SCORE", color = Muted, letterSpacing = 1.sp, fontSize = 11.sp) }
        Text("DEMO MODE  ·  NOT CONNECTED TO THE WEBSITE", modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center, color = Muted.copy(alpha = .65f), fontSize = 9.sp, letterSpacing = .7.sp)
        Spacer(Modifier.height(12.dp))
    }
    if (resetDialog) {
        AlertDialog(onDismissRequest = { resetDialog = false }, title = { Text("Reset the score?") }, text = { Text("This clears the demo score on this device.") }, confirmButton = { TextButton(onClick = { runs = 0; wickets = 0; balls = 0; resetDialog = false }) { Text("Reset") } }, dismissButton = { TextButton(onClick = { resetDialog = false }) { Text("Cancel") } })
    }
}

@Composable
private fun Stat(label: String, value: String) {
    Column { Text(label, color = Muted, fontSize = 9.sp, letterSpacing = 1.sp); Spacer(Modifier.height(5.dp)); Text(value, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp) }
}
