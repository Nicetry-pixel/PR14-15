package com.example.myapplication

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.hasAnyAncestor
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.myapplication.data.module.LoginQuest
import com.example.myapplication.ui.theme.Screen.LoginScreen
import com.example.myapplication.ui.theme.viewModule.LoginUiState
import com.example.myapplication.ui.theme.viewModule.LoginViewModule
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import org.junit.Test

import org.junit.Assert.*
import org.junit.Rule
import org.junit.runner.RunWith

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
@RunWith(AndroidJUnit4::class)
class ExampleInstrumentedTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    private class TestLoginViewModel : LoginViewModule() {
        private val _testState = MutableStateFlow<LoginUiState>(LoginUiState.Idle)
        override val uiState: StateFlow<LoginUiState> = _testState

        override fun loginTodo(loginRequest: LoginQuest) {
            if (loginRequest.identity == "kozlov@example.com" && loginRequest.password == "admin123") {
                _testState.value = LoginUiState.Success
            } else {
                _testState.value = LoginUiState.Error("Неверный логин или пароль")
            }
        }
    }

    /**
     * Тест 1: Проверка, что кнопка "Log in" активна (isEnabled) при заполнении обоих полей
     */
    @Test
    fun loginButton_isEnabled_whenFieldsAreFilled() {
        val viewModel = TestLoginViewModel()

        composeTestRule.setContent {
            LoginScreen(loginViewModel = viewModel)
        }

        composeTestRule.onNodeWithText("Email").performClick()
        composeTestRule.onNode(hasSetTextAction() and hasAnyAncestor(hasText("Email")))
            .performTextInput("kozlov@example.com")

        composeTestRule.onNodeWithText("Password").performClick()
        composeTestRule.onNode(hasSetTextAction() and hasAnyAncestor(hasText("Password")))
            .performTextInput("admin123")

        composeTestRule.onNodeWithText("Log in")
            .assertIsDisplayed()
            .assertIsEnabled()
    }

    /**
     * Тест 2: Проверка, что при вводе валидных данных осуществляется переход на другой экран (вызывается onLoginSuccess)
     */
    @Test
    fun loginScreen_navigatesToNextScreen_withValidCredentials() {
        val viewModel = TestLoginViewModel()
        var isNavigated = false

        composeTestRule.setContent {
            LoginScreen(
                onLoginSuccess = { isNavigated = true },
                loginViewModel = viewModel
            )
        }

        composeTestRule.onNode(hasSetTextAction() and hasAnyAncestor(hasText("Email")))
            .performTextInput("kozlov@example.com")
        composeTestRule.onNode(hasSetTextAction() and hasAnyAncestor(hasText("Password")))
            .performTextInput("admin123")

        composeTestRule.onNodeWithText("Log in").performClick()

        composeTestRule.waitForIdle()
        assertTrue("Ожидался переход на следующий экран при валидных данных", isNavigated)
    }

    /**
     * Тест 3: Проверка, что переход НЕ осуществляется при вводе невалидных данных и отображается ошибка
     */
    @Test
    fun loginScreen_doesNotNavigate_withInvalidCredentials() {
        val viewModel = TestLoginViewModel()
        var isNavigated = false

        composeTestRule.setContent {
            LoginScreen(
                onLoginSuccess = { isNavigated = true },
                loginViewModel = viewModel
            )
        }

        composeTestRule.onNode(hasSetTextAction() and hasAnyAncestor(hasText("Email")))
            .performTextInput("wrong@example.com")
        composeTestRule.onNode(hasSetTextAction() and hasAnyAncestor(hasText("Password")))
            .performTextInput("wrongpass")

        composeTestRule.onNodeWithText("Log in").performClick()

        composeTestRule.waitForIdle()

        assertFalse("Переход не должен выполняться при невалидных данных", isNavigated)
        composeTestRule.onNodeWithText("Неверный логин или пароль").assertIsDisplayed()
    }
}
