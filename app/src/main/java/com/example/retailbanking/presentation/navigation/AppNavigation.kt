package com.example.retailbanking.presentation.navigation

import androidx.compose.runtime.*
import androidx.navigation.compose.*
import com.example.retailbanking.presentation.screens.*
import androidx.compose.ui.platform.LocalContext
import dagger.hilt.android.EntryPointAccessors
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@EntryPoint
@InstallIn(SingletonComponent::class)
interface AuthEntryPoint {
    fun authRepository(): com.example.retailbanking.domain.repository.AuthRepository
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val auth = remember {
        EntryPointAccessors.fromApplication(context, AuthEntryPoint::class.java).authRepository()
    }
    val start = if (auth.hasSession()) Routes.HOME else Routes.SPLASH

    NavHost(navController = navController, startDestination = start) {
        composable(Routes.SPLASH) {
            SplashScreen {
                navController.navigate(Routes.LOGIN) {
                    popUpTo(Routes.SPLASH) { inclusive = true }
                }
            }
        }
        composable(Routes.LOGIN) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                }
            )
        }
        composable(Routes.HOME) {
            MainTabScreen(
                initialTab = Routes.HOME,
                onLogout = {
                    auth.logout()
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.HOME) { inclusive = true }
                    }
                }
            )
        }
    }
}