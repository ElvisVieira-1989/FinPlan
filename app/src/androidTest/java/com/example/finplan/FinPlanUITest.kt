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

            // 1. Verificar se o estado inicial (EmptyState) está visível
            composeTestRule.onNodeWithText("Bem-vindo ao FinPlan").assertIsDisplayed()
            
            // 2. Digitar a renda mensal (usando a testTag definida no MainActivity.kt)
            composeTestRule.onNodeWithTag("salary_input")
                .performClick() // Garante o foco
                .performTextInput("5000")
            
            // 3. Digitar a porcentagem de investimento
            composeTestRule.onNodeWithTag("investment_input")
                .performClick()
                .performTextInput("20")

            // 4. Verificar se os resultados apareceram (usando scroll para garantir visibilidade)
            composeTestRule.onNodeWithText("Seu Planejamento")
                .performScrollTo()
                .assertIsDisplayed()
            
            composeTestRule.onNodeWithText("Sugestões de Carteira")
                .performScrollTo()
                .assertIsDisplayed()

            // 5. Verificar a presença dos perfis (usando as tags específicas e scroll)
            composeTestRule.onNodeWithTag("profile_title_CONSERVADOR")
                .performScrollTo()
                .assertIsDisplayed()
                
            composeTestRule.onNodeWithTag("profile_title_MODERADO")
                .performScrollTo()
                .assertIsDisplayed()
                
            composeTestRule.onNodeWithTag("profile_title_AGRESSIVO")
                .performScrollTo()
                .assertIsDisplayed()

            // 6. Verificar se o botão de compartilhar apareceu na TopAppBar
            composeTestRule.onNodeWithContentDescription("Compartilhar").assertIsDisplayed()
        }
    }
}
