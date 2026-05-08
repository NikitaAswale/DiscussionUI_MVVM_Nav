package com.example.discussion_mvvm

import androidx.compose.animation.core.spring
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun Profile(navController: NavController){
    Box(modifier = Modifier.fillMaxSize()){
        Column() {
            TopPart()
            MiddlePart()
        }
        BottomPart()
    }
}

@Composable
fun TopPart(){
    Row(modifier = Modifier.fillMaxWidth()
        .padding(16.dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically) {

        Icon(Icons.Default.List, contentDescription = "",
            modifier = Modifier.size(25.dp),
            tint = Color(0xFFFf8C00))

        Spacer(Modifier.width(12.dp))

        Text("The Gallery",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Row(Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.End) {
            Icon(Icons.Default.Search, contentDescription = "",
                modifier = Modifier.size(25.dp),
                tint = Color.Gray
            )

            Spacer(Modifier.width(12.dp))

            Icon(Icons.Default.AccountCircle, contentDescription = "",
                tint = Color.White,
                modifier = Modifier.size(25.dp)
                    .clip(CircleShape)
                    .background(Color.Black)
                )
        }

    }
}

@Composable
fun MiddlePart(){

    LazyColumn() {
        item {
            Column(modifier = Modifier.fillMaxWidth()
                .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
                ) {

                Image(painter = painterResource(id = R.drawable.ic_launcher_background), contentDescription = "",
                    modifier = Modifier.size(150.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .shadow(4.dp),
                    colorFilter = ColorFilter.tint(Color.Transparent)
                )

                Spacer(Modifier.height(20.dp))

                Text("Julian Thorne",
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    color = Color.Black
                )

                Spacer(Modifier.height(10.dp))

                Text("ACADEMIC MEMBER",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2196F3),
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xFFADD8E6))
                        .padding(start = 8.dp, end = 8.dp, top = 6.dp, bottom = 6.dp)
                )

                Spacer(Modifier.height(10.dp))

                Text("Senior Curator of Digital Humanities",
                    fontWeight = FontWeight.Normal,
                    fontSize = 18.sp,
                    color = Color(0xFF2196F3)
                )

                Spacer(Modifier.height(10.dp))

                Row(modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly) {

                    Button(onClick = {},
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB7410E)),
                        modifier = Modifier) {
                        Text("Follow",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            modifier = Modifier.padding(6.dp)
                        )
                    }

                    Button(onClick = {},
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFB6C1))) {
                        Text("Message",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black,
                            modifier = Modifier.padding(6.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Row(modifier = Modifier.fillMaxWidth()
                    .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically) {
                    Card(elevation = CardDefaults.cardElevation(4.dp)) {
                        Column(modifier = Modifier
                            .size(width = 150.dp, height = 120.dp)
                            .padding(20.dp),
                            verticalArrangement = Arrangement.SpaceEvenly
                        ) {
                            Text("COURSES",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Gray
                            )
                            Text("24",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFB7410E)
                            )
                        }
                    }
                    Card(elevation = CardDefaults.cardElevation(4.dp)) {
                        Column(modifier = Modifier.
                        size(width = 150.dp, height = 120.dp)
                            .padding(20.dp) ,
                            verticalArrangement = Arrangement.SpaceEvenly
                            ){
                            Text("IMPACT",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Gray
                            )
                            Text("12.4k",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFB7410E)
                            )
                        }
                    }
                }


                Row(modifier = Modifier.fillMaxWidth()
                    .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically) {
                    Card(elevation = CardDefaults.cardElevation(4.dp)) {
                        Column(modifier = Modifier
                            .size(width = 150.dp, height = 120.dp).
                            padding(20.dp),
                            verticalArrangement = Arrangement.SpaceEvenly
                            ) {
                            Text("CURATION",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Gray
                            )
                            Text("89",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFB7410E)
                            )
                        }
                    }
                    Card(elevation = CardDefaults.cardElevation(4.dp)) {
                        Column(modifier = Modifier.size(width = 150.dp, height = 120.dp)
                            .padding(20.dp),
                            verticalArrangement = Arrangement.SpaceEvenly
                            ) {
                            Text("SCHOLARLY RANK",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Gray
                            )
                            Text("Top 5%",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFB7410E)
                            )
                        }
                    }
                }

                Spacer(Modifier.height(10.dp))

                Text("Intellectual Bio",
                    textAlign = TextAlign.Start,
                    modifier = Modifier.fillMaxWidth(),
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                Spacer(modifier = Modifier.height(15.dp))

                Text("Exploring the intersection of generative aesthetics and classic architectural principles. My work focuses on how digital spaces can maintain the +"+ "breathability"+ "of physical galleries while leveraging kinetic design. ",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Normal,
                    color = Color(0XFF3E2723)
                )

                Spacer(Modifier.height(30.dp))

                Text("Curated Circles",
                    textAlign = TextAlign.Start,
                    modifier = Modifier.fillMaxWidth(),
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(20.dp))

                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Start,
                        verticalAlignment = Alignment.CenterVertically) {
                        Image(painter = painterResource(id = R.drawable.ic_launcher_foreground), contentDescription = "",
                            modifier = Modifier.size(35.dp).clip(CircleShape)
                                .background(color = Color.Black),
                            colorFilter = ColorFilter.tint(color = Color.White),
                            )

                        Spacer(Modifier.width(20.dp))

                        Text("Modernist Typography",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                    }

                    Spacer(Modifier.height(10.dp))

                    Row(modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Start,
                        verticalAlignment = Alignment.CenterVertically) {
                        Image(painter = painterResource(id = R.drawable.ic_launcher_foreground), contentDescription = "",
                            modifier = Modifier.size(35.dp).clip(CircleShape)
                                .background(color = Color.Black),
                            colorFilter = ColorFilter.tint(color = Color.White),
                        )

                        Spacer(Modifier.width(20.dp))

                        Text("The Legacy",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                    }

                    Spacer(Modifier.height(10.dp))

                    Row(modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Start,
                        verticalAlignment = Alignment.CenterVertically) {
                        Image(painter = painterResource(id = R.drawable.ic_launcher_foreground), contentDescription = "",
                            modifier = Modifier.size(35.dp).clip(CircleShape)
                                .background(color = Color.Black),
                            colorFilter = ColorFilter.tint(color = Color.White),
                        )

                        Spacer(Modifier.width(20.dp))

                        Text("UI Systems",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                    }
                }

                Spacer(Modifier.height(40.dp))

                Row(modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        "The Editorial Feed",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text("VIEW ARCHIVE",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFB7410E)
                    )
                }

                Spacer(Modifier.height(10.dp))

                Card(modifier = Modifier.fillMaxWidth()
                    .padding(12.dp),
                    elevation = CardDefaults.cardElevation(4.dp)) {
                    Image(
                        painter = painterResource(R.drawable.ic_launcher_foreground),
                        contentDescription = "",
                        modifier = Modifier.size(width = 400.dp, height = 300.dp)
                            .clip(RectangleShape)
                            .background(color = Color.Black),
                        colorFilter = ColorFilter.tint(color = Color.White)
                    )

                    Spacer(Modifier.height(20.dp))

                    Column(modifier = Modifier.fillMaxWidth()
                        .padding(16.dp)) {

                        Text(
                            "AESTHETIC FRAMEWORKS V.04",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF2196F3)
                        )

                        Spacer(Modifier.height(10.dp))

                        Text(
                            "Mastering Kinetic Editorial Layouts",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )

                        Spacer(Modifier.height(10.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Icon(
                                Icons.Default.Person, contentDescription = "",
                                modifier = Modifier.size(25.dp),
                                tint = Color(0XFF3E2723)
                            )

                            Text(
                                "May 7, 2026",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Normal,
                                color = Color.Gray
                            )
                        }
                    }
                }

                Spacer(Modifier.height(30.dp))

                Card(modifier = Modifier.fillMaxWidth()
                    .padding(12.dp),
                    elevation = CardDefaults.cardElevation(4.dp),
                    shape = RoundedCornerShape(16.dp)) {

                    Column(modifier = Modifier.fillMaxWidth()
                        .padding(18.dp)) {

                        Text(
                            "PUBLISHED ARTICLE",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = Color(0xFFB7410E)
                        )

                        Spacer(Modifier.height(10.dp))

                        Text(
                            "The Death of the Grid: Why Asymmetric Balance Wins the Attention Economy",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )

                        Spacer(Modifier.height(20.dp))

                        Text(
                            "In an era of infinite scroll, the human eye seeks disruption. This editorial explores how intentionally breaking the traditional 12-column system creates cognitive engagement...",
                            fontSize =18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0XFF3E2723)
                        )

                        Spacer(Modifier.height(20.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Start,
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Row() {
                                Icon(
                                    Icons.Default.Email, contentDescription = "",
                                    modifier = Modifier.size(25.dp),
                                    tint = Color(0XFF3E2723)
                                )

                                Spacer(Modifier.width(10.dp))

                                Text(
                                    "42 COMMENTS",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp,
                                    color = Color(0XFF3E2723)
                                )
                            }

                            Spacer(Modifier.width(20.dp))
                            Row() {
                                Icon(
                                    Icons.Default.Favorite, contentDescription = "",
                                    modifier = Modifier.size(25.dp),
                                    tint = Color(0XFF3E2723)
                                )

                                Spacer(Modifier.width(10.dp))

                                Text(
                                    "1.2K LIKES",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp,
                                    color = Color(0XFF3E2723)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(100.dp))
        }
    }
}

@Composable
fun BottomPart(){

    Row(Modifier.fillMaxSize(),
        verticalAlignment = Alignment.Bottom) {
        Row(Modifier.fillMaxWidth().background(Color.White).padding(12.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.Bottom) {
            Column(modifier = Modifier
                .background(color = Color.LightGray, RoundedCornerShape(10.dp))
                .padding(start = 6.dp, top = 4.dp, bottom = 4.dp, end=6.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center) {
                Icon(
                    Icons.Default.Home, contentDescription = "",
                    tint = Color(0xFFB7410E),
                    modifier = Modifier
                        .size(25.dp)
                )
                Spacer(Modifier.height(2.dp))
                Text("Home",
                    color = Color(0xFFB7410E)
                )
            }
            Column(modifier = Modifier,
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center) {
                Icon(
                    Icons.Default.Search, contentDescription = "",
                    Modifier.size(25.dp)
                )
                Modifier.height(2.dp)
                Text("Search")
            }
            Column(modifier = Modifier,
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center) {
                Icon(
                    Icons.Default.Notifications, contentDescription = "",
                )
                Spacer(Modifier.height(2.dp))
                Text("Notification")
            }
            Column(modifier = Modifier,
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center) {
                Icon(
                    Icons.Default.Person, contentDescription = "",
                    Modifier.size(25.dp)
                )
                Spacer(Modifier.height(2.dp))
                Text("Profile")
            }
        }
    }
}