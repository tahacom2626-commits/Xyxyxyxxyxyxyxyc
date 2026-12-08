package com.tahamusic.player

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val player = ExoPlayer.Builder(this).build()

        setContent {
            MusicApp(
                onSelect = { uris ->
                    player.setMediaItems(uris.map { MediaItem.fromUri(it) })
                    player.prepare()
                    player.play()
                },
                onPlay = {
                    if (player.isPlaying) player.pause() else player.play()
                }
            )
        }
    }

    override fun onDestroy() {
        super.onDestroy()
    }
}

@Composable
fun MusicApp(
    onSelect: (List<Uri>) -> Unit,
    onPlay: () -> Unit
) {
    var songs by remember { mutableStateOf(listOf<Uri>()) }
    var selectedTab by remember { mutableStateOf("Home") }
    var playing by remember { mutableStateOf(false) }

    val picker = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenMultipleDocuments()
    ) { result ->
        songs = result
        if (result.isNotEmpty()) onSelect(result)
    }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Color(0xFF1ED760),
            background = Color(0xFF080B0A),
            surface = Color(0xFF151A18)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF080B0A))
                .padding(20.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "TAHA",
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Black
                )
                Text(
                    " MUSIC",
                    color = Color(0xFF1ED760),
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Black
                )
                Spacer(Modifier.weight(1f))
                Icon(Icons.Default.Headphones, null, tint = Color(0xFF1ED760))
            }

            Spacer(Modifier.height(24.dp))

            Text("Your music. Your world.", color = Color.Gray)
            Text(
                "Good music, good mood.",
                color = Color.White,
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(20.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                listOf("Home", "Search", "Library").forEach { tab ->
                    Button(
                        onClick = { selectedTab = tab },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (selectedTab == tab)
                                Color(0xFF1ED760) else Color(0xFF202724),
                            contentColor = if (selectedTab == tab)
                                Color.Black else Color.White
                        )
                    ) {
                        Text(tab)
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            if (selectedTab == "Library") {
                Text(
                    "YOUR LIBRARY",
                    color = Color(0xFF1ED760),
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(12.dp))

                Button(onClick = { picker.launch(arrayOf("audio/*")) }) {
                    Icon(Icons.Default.Add, null)
                    Spacer(Modifier.width(8.dp))
                    Text("Add music from phone / USB")
                }

                LazyColumn {
                    items(songs) { song ->
                        Text(
                            song.lastPathSegment ?: "Audio track",
                            color = Color.White,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            } else {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF18231D)
                    ),
                    shape = RoundedCornerShape(22.dp)
                ) {
                    Column(Modifier.padding(20.dp)) {
                        Text(
                            "FEATURED PLAYLIST",
                            color = Color(0xFF1ED760),
                            fontSize = 12.sp
                        )

                        Spacer(Modifier.height(12.dp))

                        Text(
                            "Drive & Vibe",
                            color = Color.White,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            "Your road trip soundtrack",
                            color = Color.LightGray
                        )

                        Spacer(Modifier.height(18.dp))

                        Button(onClick = {
                            picker.launch(arrayOf("audio/*"))
                        }) {
                            Icon(Icons.Default.FolderOpen, null)
                            Spacer(Modifier.width(8.dp))
                            Text("Choose music")
                        }
                    }
                }

                Spacer(Modifier.height(20.dp))

                Text(
                    "MADE FOR YOUR DRIVE",
                    color = Color(0xFF1ED760),
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(12.dp))

                Text(
                    "Connect your phone to your car with Bluetooth to play audio.",
                    color = Color.LightGray
                )
            }

            Spacer(Modifier.weight(1f))

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF202724)
                ),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.MusicNote,
                        null,
                        tint = Color(0xFF1ED760),
                        modifier = Modifier.size(36.dp)
                    )

                    Spacer(Modifier.width(12.dp))

                    Column(Modifier.weight(1f)) {
                        Text(
                            "TAHA MUSIC",
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Text("Ready to play", color = Color.Gray, fontSize = 12.sp)
                    }

                    IconButton(onClick = {
                        onPlay()
                        playing = !playing
                    }) {
                        Icon(
                            if (playing) Icons.Default.Pause
                            else Icons.Default.PlayArrow,
                            null,
                            tint = Color(0xFF1ED760)
                        )
                    }
                }
            }
        }
    }
}
