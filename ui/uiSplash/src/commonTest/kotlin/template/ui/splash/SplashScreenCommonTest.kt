package template.ui.splash

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.printToLog
import androidx.compose.ui.test.v2.runComposeUiTest
import kotlin.test.Test
import kotlin.test.assertEquals

internal class SplashScreenCommonTest {
    @Test
    fun loading() =
        runComposeUiTest {
            setContent { SplashScreenLoadingPreview() }
            waitForIdle()
            awaitIdle()
            onRoot().printToLog("StartTag")
            onNodeWithText("Splash: Loading").assertIsDisplayed()
        }

    @Test
    fun success() =
        runComposeUiTest {
            setContent { SplashScreenSuccessPreview() }
            waitForIdle()
            awaitIdle()
            onRoot().printToLog("StartTag")
            onNodeWithText("Splash: Preview").assertIsDisplayed()
        }

    @Test
    fun error() =
        runComposeUiTest {
            setContent { SplashScreenErrorPreview() }
            waitForIdle()
            awaitIdle()
            onRoot().printToLog("StartTag")
            onNodeWithText("Splash: Error").assertIsDisplayed()
        }

    @Test
    fun launched_shouldGoToMainScreen_whenShown() =
        runComposeUiTest {
            val initArgs = mutableListOf<String>()
            val viewModel =
                SplashViewModel(
                    navigationCallback =
                        object : SplashNavigationCallback {
                            override fun goMainScreen(initArg: String) {
                                initArgs += initArg
                            }
                        },
                )
            setContent { SplashScreen(viewModel) }
            waitUntil { initArgs.isNotEmpty() }
            waitForIdle()
            assertEquals(listOf("initArg"), initArgs)
        }
}
