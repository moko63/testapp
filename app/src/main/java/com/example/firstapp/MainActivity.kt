package com.example.firstapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.SliderState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.firstapp.ui.theme.FirstappTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            FirstappTheme {
                FontProject()
            }
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun FontProject() {
        val sliderState by remember {
            mutableStateOf(
                SliderState(
                    value = 12f,
                    valueRange = 6f..95f,
                )
            )
        }
        var textState by remember { mutableStateOf("Android") }
        var fontFamily by remember { mutableStateOf(FontFamily(Font(R.drawable.negare))) }
        val changedFont: (font: Int) -> Unit = {
            fontFamily = FontFamily(Font(it))
        }
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.CenterStart
            ) {
                Slider(
                    state = sliderState,
                    modifier = Modifier
                        .width(200.dp)
                        .graphicsLayer(
                            rotationZ = -90f,
                            transformOrigin = TransformOrigin(0.25f, 1f)
                        ),
                    colors = SliderDefaults.colors(
                        thumbColor = Color.Red,
                        activeTrackColor = Color.Magenta

                    )
                )
            }
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                BasicTextField(
                    value = textState,
                    onValueChange = { textState = it },
                    textStyle = TextStyle(
                        textAlign = TextAlign.Center,
                        fontSize = sliderState.value.sp,
                        fontFamily = fontFamily

                    )

                )
            }
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.BottomCenter
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp)
                        .horizontalScroll(rememberScrollState())
                ) {
                    Card(
                        shape = RoundedCornerShape(8.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        elevation = CardDefaults.cardElevation(8.dp),
                        modifier = Modifier.padding(end = 10.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(vertical = 6.dp, horizontal = 12.dp)
                                .clickable {
                                    changedFont(R.font.negare)
                                },
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Image(
                                painter = painterResource(R.drawable.negare),
                                contentDescription = null,
                                modifier = Modifier.size(40.dp)

                            )
                            Spacer(Modifier.height(4.dp))
                            Text("Font1")
                        }
                    }
                    Card(
                        shape = RoundedCornerShape(8.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        elevation = CardDefaults.cardElevation(8.dp),
                        modifier = Modifier.padding(end = 10.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(vertical = 6.dp, horizontal = 12.dp)
                                .clickable {
                                    changedFont(R.font.rubik)
                                },
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Image(
                                painter = painterResource(R.drawable.rubik),
                                contentDescription = null,
                                modifier = Modifier.size(40.dp)

                            )
                            Spacer(Modifier.height(4.dp))
                            Text("Font2")
                        }
                    }
                    Card(
                        shape = RoundedCornerShape(8.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        elevation = CardDefaults.cardElevation(8.dp),
                        modifier = Modifier.padding(end = 10.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(vertical = 6.dp, horizontal = 12.dp)
                                .clickable {
                                    changedFont(R.font.yekan)
                                },
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Image(
                                painter = painterResource(R.drawable.yekan),
                                contentDescription = null,
                                modifier = Modifier.size(40.dp)

                            )
                            Spacer(Modifier.height(4.dp))
                            Text("Font3")
                        }
                    }
                    Card(
                        shape = RoundedCornerShape(8.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        elevation = CardDefaults.cardElevation(8.dp),
                        modifier = Modifier.padding(end = 10.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(vertical = 6.dp, horizontal = 12.dp)
                                .clickable {
                                    changedFont(R.font.negare)
                                },
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Image(
                                painter = painterResource(R.drawable.negare),
                                contentDescription = null,
                                modifier = Modifier.size(40.dp)

                            )
                            Spacer(Modifier.height(4.dp))
                            Text("Font4")
                        }
                    }
                    Card(
                        shape = RoundedCornerShape(8.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        elevation = CardDefaults.cardElevation(8.dp),
                        modifier = Modifier.padding(end = 10.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(vertical = 6.dp, horizontal = 12.dp)
                                .clickable {
                                    changedFont(R.font.rubik)
                                },
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Image(
                                painter = painterResource(R.drawable.rubik),
                                contentDescription = null,
                                modifier = Modifier.size(40.dp)

                            )
                            Spacer(Modifier.height(4.dp))
                            Text("Font5")
                        }
                    }
                    Card(
                        shape = RoundedCornerShape(8.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        elevation = CardDefaults.cardElevation(8.dp),
                        modifier = Modifier.padding(end = 10.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(vertical = 6.dp, horizontal = 12.dp)
                                .clickable {
                                    changedFont(R.font.yekan)
                                },
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Image(
                                painter = painterResource(R.drawable.yekan),
                                contentDescription = null,
                                modifier = Modifier.size(40.dp)

                            )
                            Spacer(Modifier.height(4.dp))
                            Text("Font6")
                        }
                    }
                }
            }
        }

    }
}



