package com.example.discussion_mvvm

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController

@Composable
fun TheGallery(viewModel: CommentViewModel = viewModel(), navController: NavController) {

    val posts by viewModel.posts.collectAsState()

    Box(modifier = Modifier.fillMaxSize()) {
        Column() {
            Top_part()
            Middle_Part(posts, navController)
        }
        Bottom_Part()
    }
}

@Composable
fun Top_part(){
    Row(modifier = Modifier.fillMaxWidth()
        .padding(16.dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically) {
        Icon(Icons.Default.Menu, contentDescription = "",
            modifier = Modifier.size(25.dp),
            tint = Color(0xFFB7410E)
        )

        Spacer(Modifier.width(14.dp))

        Text("The Gallery",
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp,
            color = Color(0xFFB7410E),
        )

        Row(modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.AccountCircle, contentDescription = "",
                modifier = Modifier.size(35.dp),
                tint = Color(0xFFB7410E)
            )
        }
    }
}

@Composable
fun Middle_Part(posts : List<Post>, navController: NavController) {

    LazyColumn() {

        items(
            posts
        ) { post ->

            Card(
                modifier = Modifier.fillMaxWidth()
                    .padding(16.dp),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth()
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.Start
                )
                {
                    Image(
                        painter = painterResource(id = R.drawable.ic_launcher_foreground),
                        contentDescription = "",
                        modifier = Modifier.size(50.dp)
                            .clip(CircleShape)
                            .background(Color.Black),
                        colorFilter = ColorFilter.tint(Color.White)
                    )

                    Column(
                        modifier = Modifier.padding(start = 12.dp),
                        horizontalAlignment = Alignment.Start,
                        verticalArrangement = Arrangement.Center
                    ) {

                        Text(
                            "${post.title}",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            color = Color.Black,
                        )

                        Text(
                            "User ID: ${post.userId}",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Gray
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "${post.id}",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = Color(0xFFFf8C00),
                            modifier = Modifier.padding(4.dp),

                            )
                    }
                }

                Column(
                    modifier = Modifier.fillMaxWidth()
                        .padding(10.dp)
                ) {
                    Text(
                        "${post.body}",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    Image(
                        painter = painterResource(id = R.drawable.ic_launcher_foreground),
                        contentDescription = "",
                        modifier = Modifier.size(height = 200.dp, width = 600.dp)
                            .background(color = Color.Black),
                        colorFilter = ColorFilter.tint(Color.White)
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.Favorite, contentDescription = "",
                        modifier = Modifier.size(25.dp),
                        tint = Color(0XFF3E2723)
                    )

                    Spacer(Modifier.width(4.dp))

                    Text(
                        "1.2K",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0XFF3E2723)
                    )

                    Spacer(Modifier.width(15.dp))
                    Icon(
                        Icons.Default.Email, contentDescription = "",
                        modifier = Modifier
                            .size(25.dp)
                            .clickable{
                                navController.navigate("Screen2/${post.id}")
                            },
                        tint = Color(0XFF3E2723)
                    )

                    Spacer(Modifier.width(4.dp))

                    Text(
                        "84",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0XFF3E2723)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.ThumbUp, contentDescription = "",
                            modifier = Modifier.size(25.dp),
                            tint = Color(0XFF3E2723)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun Bottom_Part(){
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