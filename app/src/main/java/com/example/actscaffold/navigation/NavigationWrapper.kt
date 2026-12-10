package com.example.actscaffold.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.actscaffold.screens.admin.AdminScreen
import com.example.actscaffold.screens.home.HomeScreen
import com.example.actscaffold.screens.login.LoginScreen
import com.example.actscaffold.screens.login.LoginViewModel


@Composable

fun NavigationWrapper(){
    val backStack = rememberNavBackStack(Routes.Login)
    NavDisplay(
        backStack=backStack,
        onBack = {backStack.removeLastOrNull()},
        entryProvider = entryProvider {
            entry<Routes.Login> {
                LoginScreen(
                    LoginViewModel(),
                    navtoHome = {
                        nomUser ->
                        backStack.add(Routes.Home(user=nomUser))
                    },
                    navtoAdmin={
                        nomUser ->
                        backStack.add(Routes.Admin(user=nomUser))
                    }
                )
            }

            entry<Routes.Home>{
                key ->
                HomeScreen(
                    key.user,onBack={backStack.removeLastOrNull()}
                )
            }

            entry<Routes.Admin>{
                key ->
                AdminScreen(
                    user = key.user,
                    onBack = { backStack.removeLastOrNull() }
                )
            }
        }
    )
}