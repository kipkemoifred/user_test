package ke.co.tracom.usertest.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.autofill.ContentDataType.Companion.Text
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import ke.co.tracom.usertest.ui.components.UserItem
import ke.co.tracom.usertest.ui.viewmodel.UserViewModel

@Composable
fun UserListScreen(
    navController: NavController,
    viewModel: UserViewModel = hiltViewModel()
) {

    val users = viewModel.users
    val loading = viewModel.isLoading
    val error = viewModel.errorMessage


    Box(modifier = Modifier.fillMaxSize()) {

        when {

            loading -> {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            error != null -> {
                Text(
                    text = error,
                    modifier = Modifier.align(Alignment.Center),
                    color = MaterialTheme.colorScheme.error
                )
            }

            else -> {
                LazyColumn {

                    items(users) { user ->

                        UserItem(user) {

                            navController.navigate("details/${user.name}")
                        }
                    }
                }
            }
        }
    }
}