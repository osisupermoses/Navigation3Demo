package com.techiehub.navigation3demo.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import androidx.savedstate.serialization.SavedStateConfiguration
import com.techiehub.navigation3demo.screens.TodoDetailScreen
import com.techiehub.navigation3demo.screens.TodoListScreen
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

@Composable
fun NavigationRoot(
    modifier: Modifier = Modifier
) {
    val backStack = rememberNavBackStack(
        configuration = SavedStateConfiguration {
            serializersModule = SerializersModule {
                polymorphic(NavKey::class) {
                    subclass(Route.TodoList::class, Route.TodoList.serializer())
                    subclass(Route.TodoDetail::class, Route.TodoDetail.serializer())
                }
            }
        },
        Route.TodoList
    )

    NavDisplay(
        backStack = backStack,
        entryProvider = entryProvider {
            entry<Route.TodoList> {
                TodoListScreen(
                    onTodoClick = { todo ->
                        backStack.add(Route.TodoDetail(todo))
                    }
                )
            }
            entry<Route.TodoDetail> { key ->
                TodoDetailScreen(
                    todo = key.todo
                )
            }
        }
    )
}