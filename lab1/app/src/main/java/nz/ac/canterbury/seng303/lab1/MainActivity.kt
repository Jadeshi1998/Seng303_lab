package nz.ac.canterbury.seng303.lab1

import CreateNote
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.AlertDialogDefaults.containerColor
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.Key.Companion.Home
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import nz.ac.canterbury.seng303.lab1.ui.theme.Lab1Theme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // use the entire device screen size
        enableEdgeToEdge()
        setContent {
            //UI element
            Lab1Theme {
                val navController = rememberNavController()
                Scaffold(
                    containerColor = Color(0xFFE0BBE4),
                    topBar = {
                        TopAppBar(
                            title = { Text(getString(R.string.title)) },
                            navigationIcon = {
                                IconButton(onClick = { navController.popBackStack() }) {
                                    Icon(
                                        imageVector = Icons.Default.ArrowBack,
                                        contentDescription = "Back"
                                    )
                                }
                            },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = Color(0xFFE0BBE4))
                        )
                    }
                )
                //内边距
                { innerPadding ->
                    //布局容器，内容不会被 UI 的其他组件遮挡
                    Box(modifier = Modifier.padding(innerPadding)) {
                        //Navigation容器，用于NoteList承载不同的屏幕，默认显示的第一个屏幕Home
                        NavHost(navController = navController, startDestination = "Home") {
                            composable("Home") {
                                Home(navController = navController)
                            }

                            composable(
                                "NoteCardList"){
                                NoteCardList(navController)
                            }

                            composable("NoteList") {
                                NoteList(navController)
                            }

                            composable("CreateNote"){
                                CreateNote(navController)
                            }


                        }
                    }
                }
            }
            }
        }
    }

@Composable
fun Home(navController: NavController){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE0BBE4)),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text ="Welcome to Note",
            modifier = Modifier
                .padding(top = 16.dp),
            fontSize = 30.sp,
            color = Color(0xFF37003C))

        Button(onClick = { navController.navigate("NoteCardList") },
            modifier = Modifier
                .padding(top = 16.dp)
                .fillMaxWidth(0.8f),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4B0082))
        ){
            Text("Go to Note Card")
        }

        Button(onClick = { navController.navigate("NoteList") },
            modifier = Modifier
                .padding(top = 16.dp)
                .fillMaxWidth(0.8f),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4B0082))
        ){
            Text("Note List")
        }
        Button(onClick = { navController.navigate("CreateNote") },
            modifier = Modifier
                .padding(top = 16.dp)
                .fillMaxWidth(0.8f),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4B0082))
        ){
            Text("Create New Note")
        }


    }


}





