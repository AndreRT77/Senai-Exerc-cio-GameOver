package com.aulaandroid.exercciogameover

import android.R.attr.fontWeight
import android.R.attr.name
import android.R.attr.text
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.Size
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aulaandroid.exercciogameover.ui.theme.ExercícioGameOverTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExercícioGameOverTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                  PlayGameScreen(
                            modifier = Modifier.padding(paddingValues = innerPadding)
                  )
//                    GameOverScreen(
//                        modifier = Modifier.padding(innerPadding)
//                    )
                }
            }
        }
    }
}

@Composable
fun PlayGameScreen(modifier: Modifier = Modifier){
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(vertical = 50.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column() {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row() {
                    Text(
                        text = "Score: 0050",
                        color = White,
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.Bold
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Lives:",
                        color = White,
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.Bold
                    )
                    AndroidEnemy(color = Color.Green, size = 8.dp)
                    AndroidEnemy(color = Color.Green, size = 8.dp)
                    AndroidEnemy(color = Color.Green, size = 8.dp)

                }
            }
            EnemiesLines()
        }
        Column(
            modifier = Modifier,
        horizontalAlignment = Alignment.CenterHorizontally
        ) {
            PlayCharacter(
                modifier = Modifier.padding(bottom = 20.dp),
                color = Color.Blue,
                size = 70.dp
            )

            Text(
                text = "PRESS START",
                color = White,
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                fontSize = 24.sp,
                modifier = Modifier
                    .background(color = Color(0x7BFFFFFF))
                    .fillMaxWidth()
                    .padding(all = 12.dp)
            )
        }

    }
}
@Composable
fun GameOverScreen(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ){
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            AndroidEnemy(color = Color.Red, size = 70.dp)
            AndroidEnemy(color = Color.Green, size = 70.dp)
            AndroidEnemy(color = Color.Blue, size = 70.dp)
            AndroidEnemy(color = Color.Yellow, size = 70.dp)

        }
       Row() {
            Text(
                text = "Game Over",
                color = Color.White,
                fontSize = 60.sp,
               fontWeight = FontWeight.W600
            )
        }
    }
}
@Composable
fun AndroidEnemy(modifier: Modifier = Modifier, color: Color, size: Dp){
    Image(
        painter = painterResource(R.drawable.ic_android_black_24dp),
        colorFilter = ColorFilter.tint(color = color),
        contentDescription = "Enemy Icon",
        modifier = modifier.size(size = size)
    )
}

@Composable
fun EnemiesLines(){
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        AndroidEnemy(color = Color.Red, size = 70.dp)
        AndroidEnemy(color = Color.Green, size = 70.dp)
        AndroidEnemy(color = Color.Blue, size = 70.dp)
        AndroidEnemy(color = Color.Yellow, size = 70.dp)
        AndroidEnemy(color = Color.Magenta, size = 70.dp)

    }
}

@Composable
fun PlayCharacter(modifier: Modifier = Modifier, color: Color, size: Dp){
    Image(
        painter = painterResource(R.drawable.outline_adb_24),
        colorFilter = ColorFilter.tint(color = color),
        contentDescription = "Enemy Icon",
        modifier = modifier.size(size = size)
    )
}
