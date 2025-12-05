package com.example.chefnow.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.chefnow.ui.screens.ReceitaDetailScreen
import com.example.chefnow.ui.screens.ReceitasScreen
import com.example.chefnow.ui.viewmodel.ReceitasViewModel

object Routes {
    const val RECEITAS_LIST = "receitas_list"
    const val RECEITA_DETAIL = "receita_detail"
}

@Composable
fun ChefNowNavigation(
    navController: NavHostController = rememberNavController(),
    viewModel: ReceitasViewModel = viewModel()
) {
    val selectedReceita by viewModel.selectedReceita.collectAsState()
    
    NavHost(
        navController = navController,
        startDestination = Routes.RECEITAS_LIST
    ) {
        composable(Routes.RECEITAS_LIST) {
            ReceitasScreen(
                viewModel = viewModel,
                onReceitaClick = { receita ->
                    viewModel.selecionarReceita(receita)
                    navController.navigate(Routes.RECEITA_DETAIL)
                }
            )
        }
        
        composable(Routes.RECEITA_DETAIL) {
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

