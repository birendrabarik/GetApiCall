package com.example.getapicall.presentation.dashboard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.getapicall.R
import com.example.getapicall.domain.model.School
import com.example.getapicall.domain.model.UiState
import com.example.getapicall.presentation.login.LoginScreen
import com.example.getapicall.presentation.navigation.MainNavGraph
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {


            getAllData()

//           MainScreen()

        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun getAllData(modifier: Modifier = Modifier) {

        val viewModel : MainViewModel = hiltViewModel()
        val uiState by viewModel.uiState.collectAsState()

        when(uiState){
            is UiState.Loading -> {}

            is UiState.Success -> {
                val data = (uiState as UiState.Success).data
//            Text(text = data.toString())


                Scaffold (
                    topBar = {
                        TopAppBar(
                            title = { Text("Get All Data From API") }
                        )
                    }
                ){ innerPadding ->
                    Column (
                        modifier = Modifier
                            .padding(innerPadding)
                            .padding(10.dp)
                    ){
                        Text("Get All Data From API")
                        Spacer(modifier = Modifier.height(10.dp))
                        LazyColumn(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            itemsIndexed(data) { index, item ->
                                SchoolCard(school = item)
                            }
                        }
                    }

                }




            }
            is UiState.Error -> {}
        }

    }

     @Composable
    fun SchoolCard(school: School) {
        Card(
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Text(text = school.school_name ?: "Not avl")
                Spacer(modifier = Modifier.padding(6.dp))
                TextButton(onClick = {}) {
                    Text(text = "View Details")
                }
            }
        }


    }


    @Composable
    fun MainScreen() {

        MainNavGraph()


//        var currentScreen by remember { mutableStateOf("first") }
//        when (currentScreen){
//            "first" -> FirstScreen(
//                onLongClick = { currentScreen = "second"}
//            )
//            "second" -> SecondScreen(
//                onBackClick = { currentScreen = "first"}
//            )
//        }

    }

    @Composable
    fun FirstScreen(
        modifier: Modifier = Modifier,
        onLongClick: () -> Unit
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center
        ) {

            Image(
                painter = painterResource(id = R.drawable.ic_launcher_background),
                contentDescription = "image",
                modifier = Modifier.size(80.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(Modifier.height(16.dp))

            Text(
                text = "First Screen",
                color = Color.Black,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(16.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = "",
                onValueChange = { },
                label = { Text("Enter User Name") },
                singleLine = true,
                modifier = Modifier
            )

            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                value = "",
                onValueChange = { },
                label = { Text("Enter user Password") },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier

            )

            Button(
                onClick = {
                    onLongClick()
                },
                modifier = Modifier
            ) {
                Text("Login")
            }



        }
    }

    @Composable
    fun SecondScreen(
        modifier: Modifier = Modifier,
        onBackClick: ()-> Unit
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Blue)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center
        ) {

            Image(
                painter = painterResource(id = R.drawable.ic_launcher_background),
                contentDescription = "image",
                modifier = Modifier.size(80.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(Modifier.height(16.dp))

            Text(
                text = "Second Screen",
                color = Color.Black,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(16.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = "",
                onValueChange = { },
                label = { Text("Enter User Name") },
                singleLine = true,
                modifier = Modifier
            )

            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                value = "",
                onValueChange = { },
                label = { Text("Enter user Password") },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier

            )

            Button(
                onClick = { onBackClick() },
                modifier = Modifier
            ) {
                Text("Back")
            }



        }
    }

}
