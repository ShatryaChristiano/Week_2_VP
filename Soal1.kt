package com.example.week2

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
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
fun Background() {
    Box(
        modifier = Modifier
            .background(Color.LightGray)
            .fillMaxSize()
    )
}

@Composable
fun Soal1view() {
    Background()
    Column(modifier = Modifier.padding(start = 16.dp)) {
        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(top = 30.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.baseline_table_rows_24),
                contentDescription = "Hamburger",

                )
            Spacer(modifier = Modifier.weight(1f))
            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFF9800)
                ),
                modifier = Modifier
                    .padding(end = 20.dp)
                    .clip(RoundedCornerShape(20.dp))
            ) {
                Image(
                    painter = painterResource(R.drawable.baseline_add_shopping_cart_24),
                    contentDescription = "Shopping_Cart",
                )

                Text(
                    "My Basket",
                    fontSize = 15.sp,

                    )
            }
        }


        Text(
            "Hello Bella,",
            fontSize = 24.sp,
            modifier = Modifier.padding(top = 20.dp)
        )

        Text(
            "What fruid salad combo do you want today?",
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 10.dp)


        )

        TextField(
            modifier = Modifier
                .padding(top = 30.dp),
            shape = RoundedCornerShape(24.dp),
            value = "Search for fruit salad combos",
            onValueChange = {},
            leadingIcon = {
                Icon(
                    imageVector = Icons.Filled.Search,
                    contentDescription = "Search"
                )
            }

        )

        Text(
            "Recommended Combo",
            modifier = Modifier.padding(top = 20.dp, bottom = 10.dp),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Row {
            Box(
                modifier = Modifier
                    .size(150.dp, 230.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(color = Color.White)
                    .padding(top = 10.dp)

            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()

                ) {
                    Image(
                        painter = painterResource(R.drawable.pngtree_salad_png_image_12807016),
                        contentDescription = "Salad_Bowl_1",
                        modifier = Modifier
                            .size(120.dp)
                            .align(Alignment.CenterHorizontally)
                    )

                    Text("Honey lime combo",
                        modifier = Modifier.padding(start = 8.dp),
                        fontSize = 19.sp
                        )

                    Row{
                        Text("Rp. 70.000",
                            modifier = Modifier.padding(top = 10.dp, start = 8.dp),
                            color = Color(0xffd1a928)
                        )
                        Icon(painter = painterResource(R.drawable.outline_add_24),
                            contentDescription = "Add",
                            modifier = Modifier
                                .padding(top = 6.dp, start = 35.dp),
                            tint = Color(0xffd1a928)

                        )
                    }


                }
                Image(painter = painterResource(R.drawable.outline_bookmark_heart_24),
                    contentDescription = "Heart",
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(end = 8.dp)

                )

            }

            Spacer(modifier = Modifier.width(16.dp))

            Box(
                modifier = Modifier
                    .size(150.dp, 230.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(color = Color.White)
                    .padding(top = 10.dp)

            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()

                ) {
                    Image(
                        painter = painterResource(R.drawable.images__1_),
                        contentDescription = "Salad_Bowl_2",
                        modifier = Modifier
                            .size(120.dp)
                            .align(Alignment.CenterHorizontally)
                    )

                    Text("Berry manggo combo",
                        modifier = Modifier.padding(start = 8.dp),
                        fontSize = 19.sp
                    )

                    Row{
                        Text("Rp. 80.000",
                            modifier = Modifier.padding(top = 10.dp, start = 8.dp),
                            color = Color(0xffd1a928)
                        )
                        Icon(painter = painterResource(R.drawable.outline_add_24),
                            contentDescription = "Add",
                            modifier = Modifier
                                .padding(top = 6.dp, start = 35.dp),
                            tint = Color(0xffd1a928)

                        )
                    }


                }
                Image(painter = painterResource(R.drawable.outline_bookmark_heart_24),
                    contentDescription = "Heart",
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(end = 8.dp)

                )

            }


        }

        Row(modifier = Modifier.padding(top = 40.dp)) {
            Text(
                "Hottest",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
            
            Text(
                "Popular",
                fontSize = 17.sp,
                modifier = Modifier.padding(start = 20.dp)
            )

            Text(
                "New combo",
                fontSize = 17.sp,
                modifier = Modifier.padding(start = 20.dp)
            )

            Text(
                "Top",
                fontSize = 17.sp,
                modifier = Modifier.padding(start = 20.dp)
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(top = 30.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(150.dp, 170.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(color = Color(0xfff3d87c))

            ){
                Column(modifier = Modifier
                    .fillMaxWidth()
                ) {
                        Image(painter = painterResource(R.drawable.pngtree_vegetable_salad_png_image_17276515),
                            contentDescription = "Salad_Bowl_3",
                            modifier = Modifier
                                .padding(top = 20.dp)
                                .size(100.dp)
                                .align(Alignment.CenterHorizontally)
                        )

                    Text("Quinoa fruit salad",
                        fontSize = 14.sp,
                        modifier = Modifier.padding(start = 8.dp)
                        )
                Row {
                    Text("Rp. 100.000",
                        modifier = Modifier
                            .padding(start = 8.dp, top = 5.dp),
                        color = Color(0xffd1a928)
                    )

                    Icon(painter = painterResource(R.drawable.outline_add_24),
                        contentDescription = "Add",
                        modifier = Modifier.padding(start = 25.dp),
                        tint = Color(0xffd1a928)
                        )
                }


                }
                Image(painter = painterResource(R.drawable.outline_bookmark_heart_24),
                    contentDescription = "Heart",
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = 8.dp, end = 8.dp)
                )

            }
    Spacer(modifier = Modifier.width(16.dp))

            Box(
                modifier = Modifier
                    .size(150.dp, 170.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(color = Color(0xffe4d3e3))

            ){
                Column(modifier = Modifier
                    .fillMaxWidth()
                ) {
                    Image(painter = painterResource(R.drawable.pngtree_salad_png_image_12807016),
                        contentDescription = "Salad_Bowl_4",
                        modifier = Modifier
                            .padding(top = 20.dp)
                            .size(100.dp)
                            .align(Alignment.CenterHorizontally)
                    )

                    Text("Tropical fruit salad",
                        fontSize = 14.sp,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                    Row {
                        Text("Rp. 97.000",
                            modifier = Modifier
                                .padding(start = 8.dp, top = 5.dp),
                            color = Color(0xffd1a928)
                        )

                        Icon(painter = painterResource(R.drawable.outline_add_24),
                            contentDescription = "Add",
                            modifier = Modifier.padding(start = 25.dp),
                            tint = Color(0xffd1a928)
                        )
                    }


                }
                Image(painter = painterResource(R.drawable.outline_bookmark_heart_24),
                    contentDescription = "Heart",
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = 8.dp, end = 8.dp)
                )

            }

    Spacer(modifier = Modifier.width(16.dp))

            Box(
                modifier = Modifier
                    .size(150.dp, 170.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(color = Color(0xffc6d4e0))

            ){
                Column(modifier = Modifier
                    .fillMaxWidth()
                ) {
                    Image(painter = painterResource(R.drawable.pngtree_salad_png_image_12807016),
                        contentDescription = "Salad_Bowl_5",
                        modifier = Modifier
                            .padding(top = 20.dp)
                            .size(100.dp)
                            .align(Alignment.CenterHorizontally)
                    )

                    Text("Melon fruit salad",
                        fontSize = 14.sp,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                    Row {
                        Text("Rp. 120.000",
                            modifier = Modifier
                                .padding(start = 8.dp, top = 5.dp),
                            color = Color(0xffd1a928)
                        )

                        Icon(painter = painterResource(R.drawable.outline_add_24),
                            contentDescription = "Add",
                            modifier = Modifier.padding(start = 25.dp),
                            tint = Color(0xffd1a928)
                        )
                    }


                }
                Image(painter = painterResource(R.drawable.outline_bookmark_heart_24),
                    contentDescription = "Heart",
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = 8.dp, end = 8.dp)
                )

            }

        }

    }


}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Soal1preview() {
    Soal1view()
}