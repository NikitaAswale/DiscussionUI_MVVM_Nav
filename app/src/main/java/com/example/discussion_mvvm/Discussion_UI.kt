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
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
fun Discussion_UI(viewModel: CommentViewModel = viewModel(), navController: NavController, postId: Int){

    val comments by viewModel.comments.collectAsState()

    LaunchedEffect(postId) {
        viewModel.fetchComments(postId)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column()
        {
            Top()
            Middle(comments, navController)
        }
        Bottom()
    }
}


@Composable
fun Top(){
    Row(modifier = Modifier.fillMaxWidth()
        .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically) {
        Icon(Icons.Default.ArrowBack, contentDescription = "",
            tint = Color(0xFFB7410E),
            modifier = Modifier.size(25.dp),
        )

        Spacer(Modifier.width(16.dp))

        Text("Discussion",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Row(Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End,
            ) {
            Icon(Icons.Default.MoreVert, contentDescription = "",
                tint = Color(0xFFB7410E),
                modifier = Modifier.size(25.dp)
            )
        }
    }
}

@Composable
fun Middle(comment : List<Comment>, navController: NavController) {
    Column(
        Modifier
            .fillMaxSize()
            .background(color = Color.LightGray)
            .padding(16.dp)
    ) {

        LazyColumn() {

            items(comment
            ) { com ->

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(1.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFafa))
                ) {
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Image(
                            painter = painterResource(R.drawable.ic_launcher_foreground),
                            contentDescription = "",
                            modifier = Modifier.size(50.dp)
                                .clickable{
                                    navController.navigate("Screen3")
                                }
                                .clip(CircleShape)
                                .background(Color.Black),
                            colorFilter = ColorFilter.tint(color = Color.White)

                        )

                        Column(
                            Modifier.fillMaxWidth()
                                .padding(start = 16.dp),
                            horizontalAlignment = Alignment.Start,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                "${com.name}",
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Black
                            )

                            Spacer(Modifier.height(8.dp))

                            Text(
                                "${com.body}",
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp
                            )
                        }

                        Row(
                            Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                "${com.email}",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Gray
                            )
                        }
                    }
                }

                Spacer(Modifier.height(16.dp))

            }
        }

    }
}

@Composable
fun Bottom(){
    Row(Modifier.fillMaxSize(),
        verticalAlignment = Alignment.Bottom) {
        Row(Modifier.fillMaxWidth().background(Color.White).padding(12.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.Bottom) {
            Icon(Icons.Default.Home, contentDescription = "",
                Modifier.size(25.dp),
                )
            Icon(Icons.Default.Search, contentDescription = "",
                Modifier.size(25.dp))
            Icon(Icons.Default.Notifications, contentDescription = "",
                tint = Color(0xFFB7410E),
                modifier = Modifier
                    .background(color = Color.LightGray, CircleShape)
                    .padding(4.dp)
                    .size(25.dp)

            )
            Icon(Icons.Default.Person, contentDescription = "",
                Modifier.size(25.dp))
        }
    }
}
