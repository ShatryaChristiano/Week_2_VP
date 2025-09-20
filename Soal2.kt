package com.example.week2

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Background2() {
    Box(
        modifier = Modifier
            .background(Color(0xffffbf5c))
            .fillMaxWidth()
            .height(120.dp)
    ) {
        Row(modifier = Modifier.padding(top = 40.dp, start = 10.dp)) {
            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xffe4e4e4)
                ),
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
            ) {
                Icon(
                    painter = painterResource(R.drawable.outline_arrow_back_24),
                    contentDescription = "Arrow"
                )

                Text("Go Back")
            }

            Text(
                "My Basket",
                fontSize = 20.sp,
                color = Color.White,
                modifier = Modifier
                    .align(Alignment.CenterVertically)
                    .padding(start = 25.dp)
            )
        }
    }
}

@Composable
fun Soal2View() {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Background2()

        Box(
            modifier = Modifier
                .background(Color.LightGray)
                .height(100.dp)
                .fillMaxWidth()
        ) {
            Row {
                Image(
                    painter = painterResource(R.drawable.pngtree_vegetable_salad_png_image_17276515),
                    contentDescription = "Salad",
                    modifier = Modifier
                        .size(70.dp)
                        .padding(top = 20.dp, start = 20.dp)
                )

                Text(
                    "Quinoa fruid salad",
                    modifier = Modifier
                        .padding(top = 25.dp, start = 15.dp),
                    fontSize = 15.sp
                )
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    "Rp. 200.000",
                    modifier = Modifier
                        .padding(top = 40.dp, end = 40.dp),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold

                )

            }
            Text(
                "2 x Rp. 100.000",
                modifier = Modifier.padding(top = 50.dp, start = 87.dp)
            )
        }
        Text(
            "X",
            modifier = Modifier
                .align(Alignment.End)
                .padding(end = 30.dp, top = 30.dp),
            fontSize = 20.sp
        )

        Text(
            "Card Holders Name",
            modifier = Modifier
                .padding(start = 20.dp, top = 30.dp),
            fontSize = 17.sp,
            fontWeight = FontWeight.SemiBold
        )

        OutlinedTextField(
            value = "Bella Hadid",
            onValueChange = {},
            modifier = Modifier
                .padding(start = 20.dp, top = 10.dp),
            shape = RoundedCornerShape(10.dp)
        )

        Text(
            "Card Number",
            modifier = Modifier
                .padding(start = 20.dp, top = 20.dp),
            fontSize = 17.sp,
            fontWeight = FontWeight.SemiBold
        )

        OutlinedTextField(
            value = "1234 5678 9012 1314",
            onValueChange = {},
            modifier = Modifier
                .padding(start = 20.dp, top = 10.dp),
            shape = RoundedCornerShape(10.dp)
        )

        Row {
            Column {

                Text(
                    "Date",
                    modifier = Modifier
                        .padding(top = 20.dp, start = 20.dp),
                    fontSize = 17.sp,
                    fontWeight = FontWeight.SemiBold
                )
                OutlinedTextField(
                    value = "10/30",
                    onValueChange = {},
                    modifier = Modifier
                        .padding(start = 20.dp, top = 10.dp)
                        .size(150.dp, 50.dp),
                    shape = RoundedCornerShape(10.dp)
                )
            }

            Column {
                Text(
                    "CCV",
                    modifier = Modifier
                        .padding(top = 20.dp, start = 40.dp),
                    fontSize = 17.sp,
                    fontWeight = FontWeight.SemiBold
                )

                OutlinedTextField(
                    value = "123",
                    onValueChange = {},
                    modifier = Modifier
                        .padding(start = 40.dp, top = 10.dp)
                        .size(150.dp, 50.dp),
                    shape = RoundedCornerShape(10.dp)
                )
            }
        }
        Button(
            onClick = {},
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xffffbf5c)
            ),
            modifier = Modifier
                .size(height = 120.dp, width = 300.dp)
                .padding(top = 70.dp, end = 20.dp)
                .clip(RoundedCornerShape(10.dp))
                .align(Alignment.CenterHorizontally)
                .fillMaxWidth()
        ) {
            Text("Complete Order")
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Soal2Preview() {
    Soal2View()
}