package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.data.module.LoginQuest
import com.example.myapplication.data.module.UserRecord
import com.example.myapplication.data.service.TokenDataStore
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.ui.theme.Screen.AppNavigation
import com.example.myapplication.ui.theme.Screen.Routes
import com.example.myapplication.ui.theme.Screen.TodoScreen
import com.example.myapplication.ui.theme.viewModule.AuthViewModel
import com.example.myapplication.ui.theme.viewModule.LoginViewModule
import com.example.myapplication.ui.theme.viewModule.TodoViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        TokenDataStore.init(applicationContext)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
//            val product: ProductViewModule = viewModel()
//            product.loadProduct()

//            val ingredient = listOf("Куриное филе","сливки","чеснок","сливочное масло","растительное масло","твердый сыр","соль","черный перец","итальянские травы")
//            val WRe_cip = Recipe("Куриное филе в сливочно-чесночном соусе",
//                ingredient,
//                25, "Легкая")
//            val rec: RecipeViewModule = viewModel()
//           rec.loadRecipe(WRe_cip)
                //               val upUser: UserViewModel = viewModel()
                //               upuser.putUsers(userId = 67)

//              val delPost: PostsViewModule = viewModel()
//                delpost.deletePosts(30)

                //val user = UserRecord("Kirill", "Kozlov", "kozlov@example.com", "admin123", "admin123", "2026-11-26T10:00:00.123Z","2026-11-26T10:00:00.123Z")
//                TodoScreen()
//                val login = LoginQuest("kozlov@example.com", "admin123")
//
//                val authViewModel: AuthViewModel = viewModel()
//                authViewModel.createUser(user)
//                val loadTodosViewModel: LoginViewModule = viewModel()
//                LaunchedEffect(Unit) {
//                    loadTodosViewModel.loginTodo(login)
                val navController = rememberNavController()
                AppNavigation(
                    modifier = Modifier.fillMaxSize(),
                    navController = navController,
                    startDestination = Routes.LOGIN
                )
                }
            }

        }
    }