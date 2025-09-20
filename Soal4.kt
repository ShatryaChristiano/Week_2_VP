package com.example.week2

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.TextStyle

val Poppins = FontFamily(
    Font(R.font.poppins_light, FontWeight.Normal),
    Font(R.font.poppins_semibold, FontWeight.SemiBold)
)

val PoppinsTextStyle = TextStyle(
    fontFamily = Poppins,
    fontWeight = FontWeight.Normal,
    fontSize = 14.sp
)

@Composable
fun Soal4View() {
    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Image(
            painter = painterResource(R.drawable.resource__),
            contentDescription = "Image",
            modifier = Modifier
                .fillMaxWidth()
                .height(350.dp),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xff87726d))
        ) {
            Column {
                Icon(
                    painter = painterResource(R.drawable.outline_horizontal_rule_24),
                    contentDescription = "Line",
                    modifier = Modifier
                        .fillMaxWidth()
                        .size(30.dp)
                )
                Text(
                    "My Travel Log",
                    modifier = Modifier
                        .fillMaxWidth(),
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Center,
                    fontFamily = Poppins,
                    fontSize = 40.sp,

                    color = Color.White
                )
                Text(
                    "Sydney Opera House",
                    modifier = Modifier
                        .padding(top = 20.dp, start = 20.dp),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = Poppins,
                    color = Color.White
                )
                Row {
                    Icon(
                        painter = painterResource(R.drawable.baseline_location_pin_24),
                        contentDescription = "Location",
                        modifier = Modifier
                            .padding(top = 10.dp, start = 15.dp),
                        tint = Color(0xff652938)
                    )
                    Text(
                        "Sydney, Australia",
                        modifier = Modifier
                            .padding(top = 13.dp),
                        color = Color.White,
                        fontFamily = Poppins
                    )
                }
                Row(
                    modifier = Modifier
                        .padding(top = 5.dp)
                ) {
                    Icon(
                        painter = painterResource(R.drawable.baseline_star_24),
                        contentDescription = "Star",
                        modifier = Modifier
                            .padding(start = 15.dp),
                        tint = Color(0xffeeb84f)
                    )
                    Icon(
                        painter = painterResource(R.drawable.baseline_star_24),
                        contentDescription = "Star",
                        tint = Color(0xffeeb84f)
                    )
                    Icon(
                        painter = painterResource(R.drawable.baseline_star_24),
                        contentDescription = "Star",
                        tint = Color(0xffeeb84f)
                    )
                    Icon(
                        painter = painterResource(R.drawable.baseline_star_24),
                        contentDescription = "Star",
                        tint = Color(0xffeeb84f)
                    )
                    Icon(
                        painter = painterResource(R.drawable.outline_star_24),
                        contentDescription = "Star",
                        tint = Color.White
                    )
                    Text(
                        "4.0",
                        modifier = Modifier
                            .padding(top = 3.dp, start = 5.dp),
                        fontSize = 17.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )
                }
                OutlinedTextField(
                    value = "What did you enjoy most about your trip?",
                    onValueChange = {},
                    modifier = Modifier
                        .padding(top = 10.dp, start = 15.dp, end = 15.dp)
                        .fillMaxWidth(),
                    textStyle = PoppinsTextStyle,
                    leadingIcon = {
                        Icon(
                            painter = painterResource(R.drawable.baseline_thumb_up_24),
                            contentDescription = "Thumb",
                            tint = Color(0xfffadfde)
                        )
                    },
                    colors = TextFieldDefaults.colors(
                        unfocusedTextColor = Color.White,
                        unfocusedContainerColor = Color.Transparent
                    )
                )
                OutlinedTextField(
                    value = "What was your favorite spot?",
                    onValueChange = {},
                    modifier = Modifier
                        .padding(top = 10.dp, start = 15.dp, end = 15.dp)
                        .fillMaxWidth(),
                    textStyle = PoppinsTextStyle,
                    leadingIcon = {
                        Icon(
                            painter = painterResource(R.drawable.baseline_favorite_24),
                            contentDescription = "Heart",
                            tint = Color(0xfffadfde)
                        )
                    },
                    colors = TextFieldDefaults.colors(
                        unfocusedTextColor = Color.White,
                        unfocusedContainerColor = Color.Transparent
                    )
                )
                OutlinedTextField(
                    value = "Anything else you'd like to add?",
                    onValueChange = {},
                    modifier = Modifier
                        .padding(top = 10.dp, start = 15.dp, end = 15.dp)
                        .fillMaxWidth(),
                    textStyle = PoppinsTextStyle,
                    leadingIcon = {
                        Icon(
                            painter = painterResource(R.drawable.baseline_info_24),
                            contentDescription = "Info",
                            tint = Color(0xfffadfde)
                        )
                    },
                    colors = TextFieldDefaults.colors(
                        unfocusedTextColor = Color.White,
                        unfocusedContainerColor = Color.Transparent
                    )
                )
                Row {
                    Button(
                        onClick = {},
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Red
                        ),
                        modifier = Modifier
                            .padding(top = 20.dp, start = 60.dp)
                            .width(120.dp),

                        ) {
                        Text(
                            "Discard",
                            fontFamily = Poppins
                        )
                    }

                    Button(
                        onClick = {},
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xff9d8883)
                        ),
                        modifier = Modifier
                            .padding(top = 20.dp, start = 30.dp)
                            .width(120.dp)
                    ) {
                        Text(
                            "Save",
                            fontFamily = Poppins

                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Soal4Preview() {
    Soal4View()
}