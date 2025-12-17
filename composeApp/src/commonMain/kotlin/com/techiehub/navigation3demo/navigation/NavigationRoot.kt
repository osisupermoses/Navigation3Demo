package com.techiehub.navigation3demo.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import androidx.savedstate.serialization.SavedStateConfiguration
import com.techiehub.navigation3demo.auth.AuthNavigation
import com.techiehub.navigation3demo.screens.TodoDetailScreen
import com.techiehub.navigation3demo.screens.TodoListScreen
import com.techiehub.navigation3demo.screens.TodoNavigation
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

@Composable
fun NavigationRoot(
    modifier: Modifier = Modifier
) {
    val rootBackStack = rememberNavBackStack(
        // configuration param here is only required in KMP, Android source-set do not require it
        configuration = SavedStateConfiguration {
            serializersModule = SerializersModule {
                polymorphic(NavKey::class) {
                    subclass(Route.Auth::class, Route.Auth.serializer())
                    subclass(Route.Todo::class, Route.Todo.serializer())
                }
            }
        },
        Route.Auth
    )

    NavDisplay(
        modifier = modifier,
        backStack = rootBackStack,
        entryDecorators = listOf(
            // preserve and restore saved state across navigation.
            rememberSaveableStateHolderNavEntryDecorator(),

            // 1. Ensures a ViewModelStore is attached to the destination.
            // 2. When you enter the destination, a ViewModel is created using that store.
            // 3. When the destination is popped, the store is cleared and the ViewModel is destroyed.
            // The lambda { } is optional; you can use it to customize behavior on creation or disposal, but often left empty.
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<Route.Auth> {
                AuthNavigation(
                    onLogin = {
                        rootBackStack.remove(Route.Auth) // remove so we don't have to navigate back to auth after login success
                        rootBackStack.add(Route.Todo)
                    }
                )
            }
            entry<Route.Todo> {
                TodoNavigation()
            }
        }
    )
}