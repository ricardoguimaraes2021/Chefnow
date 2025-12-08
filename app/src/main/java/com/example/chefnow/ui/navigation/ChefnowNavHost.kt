package com.example.chefnow.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.chefnow.ui.screens.ReceitaDetailScreen
import com.example.chefnow.ui.screens.ReceitasScreen
import com.example.chefnow.ui.viewmodel.ReceitasViewModel

@Composable
fun ChefnowNavHost(
    navController: NavHostController = rememberNavController(),
    viewModel: ReceitasViewModel = hiltViewModel()
) {
    val selectedReceita by viewModel.selectedReceita.collectAsState()
    
    NavHost(
        navController = navController,
        startDestination = NavRoutes.RECEITAS_LIST
    ) {
        composable(NavRoutes.RECEITAS_LIST) {
            ReceitasScreen(
                viewModel = viewModel,
                onReceitaClick = { receita ->
                    viewModel.selecionarReceita(receita)
                    navController.navigate(NavRoutes.RECEITA_DETAIL)
                }
            )
        }
        
        composable(NavRoutes.RECEITA_DETAIL) {
            selectedReceita?.let { receita ->
                ReceitaDetailScreen(
                    receita = receita,
                    onBackClick = {
                        viewModel.limparSelecao()
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}

