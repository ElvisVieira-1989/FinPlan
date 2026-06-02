package com.example.finplan

import android.content.Intent
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class FinPlanUITest {

    @get:Rule
    val composeTestRule = createEmptyComposeRule()

    @Test
    fun testAppFlowAndAcessibility() {
        // Lançar a atividade com o extra IS_TESTING para evitar o diálogo de permissão de localização
        // e outros comportamentos que podem interferir no teste de UI.
        val intent = Intent(ApplicationProvider.getApplicationContext(), MainActivity::class.java).apply {
            putExtra("IS_TESTING", true)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        
        ActivityScenario.launch<MainActivity>(intent).use {
            // Aguarda a UI carregar
            composeTestRule.waitForIdle()

            // 1. Verificar se o estado inicial (EmptyState) está visível com os novos textos
            composeTestRule.onNodeWithText("Bem-vindo ao FinPlan").assertIsDisplayed()
            composeTestRule.onNodeWithText("Seu guia prático de finanças").assertIsDisplayed()
            
            // 2. Verificar se o novo título da seção de input está correto
            composeTestRule.onNodeWithText("Sugestões de Investimento").assertIsDisplayed()
            composeTestRule.onNodeWithText("Receba sugestões para composição dos seus investimentos").assertIsDisplayed()
            
            // 3. Digitar a renda mensal
            composeTestRule.onNodeWithTag("salary_input")
                .performClick() // Garante o foco
                .performTextInput("5000")
            
            // 4. Digitar a porcentagem de investimento
            composeTestRule.onNodeWithTag("investment_input")
                .performClick()
                .performTextInput("20")

            // 5. Verificar se os resultados apareceram (usando scroll para garantir visibilidade)
            composeTestRule.onNodeWithText("Seu Planejamento")
                .performScrollTo()
                .assertIsDisplayed()
            
            composeTestRule.onNodeWithText("Sugestões de Carteira")
                .performScrollTo()
                .assertIsDisplayed()

            // 6. Verificar a presença dos perfis (usando as tags específicas e scroll)
            composeTestRule.onNodeWithTag("profile_title_CONSERVADOR")
                .performScrollTo()
                .assertIsDisplayed()
                
            composeTestRule.onNodeWithTag("profile_title_MODERADO")
                .performScrollTo()
                .assertIsDisplayed()
                
            composeTestRule.onNodeWithTag("profile_title_AGRESSIVO")
                .performScrollTo()
                .assertIsDisplayed()

            // 7. Verificar se o botão de compartilhar apareceu na TopAppBar
            composeTestRule.onNodeWithContentDescription("Compartilhar").assertIsDisplayed()
        }
    }

    @Test
    fun testNavigationToFinancialGuidance() {
        val intent = Intent(ApplicationProvider.getApplicationContext(), MainActivity::class.java).apply {
            putExtra("IS_TESTING", true)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }

        ActivityScenario.launch<MainActivity>(intent).use {
            composeTestRule.waitForIdle()

            // 1. Clicar no card de Orientações Financeiras
            composeTestRule.onNodeWithTag("card_financial_guidance").performClick()

            // 2. Verificar se a tela de Orientações abriu
            composeTestRule.onNodeWithText("Guia de Educação Financeira").assertIsDisplayed()
            composeTestRule.onNodeWithText("Introdução").assertIsDisplayed()

            // 3. Abrir um capítulo (ex: Capítulo 1)
            composeTestRule.onNodeWithText("Capítulo 1: Compreendendo o Dinheiro").performClick()

            // 4. Verificar se o conteúdo do capítulo apareceu
            composeTestRule.onNodeWithText("1.1 O que é dinheiro?").assertIsDisplayed()

            // 5. Voltar para a tela principal
            composeTestRule.onNodeWithContentDescription("Voltar").performClick()

            // 6. Verificar se voltou para a tela inicial
            composeTestRule.onNodeWithText("Bem-vindo ao FinPlan").assertIsDisplayed()
        }
    }
}
