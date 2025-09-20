package com.example.week2

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Background3() {
    Box(
        modifier = Modifier
            .background(Color(0xff325f58))
            .height(315.dp)
            .fillMaxWidth()
    ) {
        Column {
            Row(
                modifier = Modifier
                    .padding(top = 30.dp, start = 10.dp),
            ) {
                Text(
                    "Beranda",

                    fontSize = 25.sp,
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.weight(1f))
                Image(
                    painter = painterResource(R.drawable.baseline_notifications_24),
                    contentDescription = "Notification",
                    modifier = Modifier
                        .padding(end = 10.dp)
                        .size(30.dp),
                    colorFilter = ColorFilter.tint(Color.White)
                )
            }
            Image(
                painter = painterResource(R.drawable.green_simple_welcome_banner),
                contentDescription = "Banner",
                modifier = Modifier
                    .padding(10.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .fillMaxWidth()
            )
            Row(
                modifier = Modifier
                    .padding(top = 20.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,


                ) {
                Image(
                    painter = painterResource(R.drawable.baseline_circle_24),
                    contentDescription = "Circle_Filled",
                    modifier = Modifier
                        .size(15.dp),
                    colorFilter = ColorFilter.tint(Color.White)


                )
                Image(
                    painter = painterResource(R.drawable.baseline_circle_24),
                    contentDescription = "Circle_Outline",
                    modifier = Modifier
                        .padding(start = 10.dp)
                        .size(15.dp),
                    colorFilter = ColorFilter.tint(Color.Gray)
                )
            }

        }

    }
}

@Composable
fun Soal3View() {
    Column(
        modifier = Modifier
            .background(Color.White)
    ) {
        Column {
            Background3()

            Image(
                painter = painterResource(R.drawable.outline_horizontal_rule_24),
                contentDescription = "Line",
                modifier = Modifier
                    .size(100.dp)
                    .align(Alignment.CenterHorizontally)
            )

            Text(
                "Pengajuan Permohonan dan Status",
                modifier = Modifier
                    .padding(start = 20.dp),
                fontSize = 25.sp,
                color = Color(0xff11375c),
                fontWeight = FontWeight.SemiBold
            )
            Box(
                modifier = Modifier
                    .padding(top = 20.dp, start = 15.dp)
                    .size(height = 50.dp, width = 240.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(Color(0xff11375c))

            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically

                ) {
                    Text(
                        "Pengajuan Permohonan",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White,
                    )

                    Image(
                        painter = painterResource(R.drawable.baseline_add_circle_24),
                        contentDescription = "Add",
                        modifier = Modifier
                            .padding(start = 10.dp)
                    )
                }
            }
        }

        Box(
            modifier = Modifier
                .padding(top = 20.dp, start = 15.dp)
                .size(height = 180.dp, width = 330.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(Color(0xff325f58))
        ) {
            Column {
                Row(
                    modifier = Modifier
                        .padding(top = 20.dp, start = 10.dp)
                ) {
                    Text(
                        "Shatrya Christiano Chandra",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )

                    Image(
                        painter = painterResource(R.drawable.outline_arrow_forward_ios_24),
                        contentDescription = "Arrow",
                        modifier = Modifier
                            .padding(start = 40.dp)
                    )
                }
                Text(
                    "Jumlah Pemohon      : 1 orang",
                    modifier = Modifier
                        .padding(top = 10.dp, start = 10.dp),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
                Text(
                    "Tanggal Kedatangan : Selasa, 2 September 2025",
                    modifier = Modifier
                        .padding(top = 10.dp, start = 10.dp),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
                Text(
                    "Jam Kedatangan        : (10.01-11.00)",
                    modifier = Modifier
                        .padding(top = 10.dp, start = 10.dp),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )

                Divider(
                    modifier = Modifier
                        .padding(10.dp)
                )

                Text(
                    "Status                            : SUDAH TERBAYAR",
                    modifier = Modifier
                        .padding(top = 10.dp, start = 10.dp),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
            }
        }

        Box(
            modifier = Modifier
                .padding(top = 20.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(Color(0xff11375c))
                .fillMaxSize()

        ) {
            Column {
                Row {
                    Image(
                        painter = painterResource(R.drawable.baseline_home_24),
                        contentDescription = "Home",
                        modifier = Modifier
                            .padding(top = 15.dp, start = 40.dp)
                            .size(30.dp)
                    )
                    Image(
                        painter = painterResource(R.drawable.baseline_book_24),
                        contentDescription = "Book",
                        modifier = Modifier
                            .padding(top = 15.dp, start = 70.dp)
                            .size(30.dp)
                    )
                    Image(
                        painter = painterResource(R.drawable.outline_info_24),
                        contentDescription = "Info",
                        modifier = Modifier
                            .padding(top = 15.dp, start = 70.dp)
                            .size(30.dp)
                    )
                    Image(
                        painter = painterResource(R.drawable.baseline_person_24),
                        contentDescription = "Profile",
                        modifier = Modifier
                            .padding(top = 15.dp, start = 60.dp)
                            .size(30.dp)
                    )
                }
                Row {
                    Text(
                        "Beranda",
                        modifier = Modifier
                            .padding(top = 5.dp, start = 30.dp),
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )
                    Text(
                        "Riwayat",
                        modifier = Modifier
                            .padding(top = 5.dp, start = 50.dp),
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )
                    Text(
                        "Informasi",
                        modifier = Modifier
                            .padding(top = 5.dp, start = 45.dp),
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )
                    Text(
                        "Profile",
                        modifier = Modifier
                            .padding(top = 5.dp, start = 40.dp),
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Soal3Preview() {
    Soal3View()
}