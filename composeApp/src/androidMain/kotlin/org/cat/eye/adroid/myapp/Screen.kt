package org.cat.eye.adroid.myapp

sealed class Screen(val route: String) {
    object Welcome : Screen("welcome")
    object Login : Screen("login")
}