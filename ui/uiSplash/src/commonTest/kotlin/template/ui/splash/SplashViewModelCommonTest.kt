package template.ui.splash

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
internal class SplashViewModelCommonTest {
    private val testDispatcher = StandardTestDispatcher()

    @BeforeTest
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @AfterTest
    fun tearDown() {
        Dispatchers.resetMain()
    }

    private class FakeSplashNavigationCallback : SplashNavigationCallback {
        val initArgs = mutableListOf<String>()

        override fun goMainScreen(initArg: String) {
            initArgs += initArg
        }
    }

    @Test
    fun viewState_shouldBeLoading_andNotNavigate_initially() =
        runTest(testDispatcher) {
            val navigationCallback = FakeSplashNavigationCallback()
            val viewModel = SplashViewModel(navigationCallback)
            testDispatcher.scheduler.advanceUntilIdle()

            assertEquals(SplashViewState.Loading, viewModel.viewState.value)
            assertEquals(emptyList(), navigationCallback.initArgs)
        }

    @Test
    fun onEvent_shouldGoToMainScreen_whenLaunchedReceived() =
        runTest(testDispatcher) {
            val navigationCallback = FakeSplashNavigationCallback()
            val viewModel = SplashViewModel(navigationCallback)

            viewModel.onEvent(SplashViewEvent.Launched)
            testDispatcher.scheduler.advanceUntilIdle()

            assertEquals(listOf("initArg"), navigationCallback.initArgs)
        }
}
