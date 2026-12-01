package com.example.myapplication.ui.theme.Screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.data.module.Todo
import com.example.myapplication.ui.theme.components.TodoSwitchRow
import com.example.myapplication.ui.theme.viewModule.LoginViewModule
import com.example.myapplication.ui.theme.viewModule.TodoViewModel

@Composable
fun TodoScreen(
    modifier: Modifier = Modifier,
    getTodosViewModel: TodoViewModel = viewModel(),
    onTodoClick: (String) -> Unit = {}
)
{
    val todoo by getTodosViewModel.todos.collectAsStateWithLifecycle()

    LaunchedEffect(Unit){
        getTodosViewModel.loadTodo()
    }

    Column(
        modifier = modifier.padding(20.dp).fillMaxSize()
    ) {
        Spacer(modifier = Modifier.height(50.dp))
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(18.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(todoo) { item ->
                TodoSwitchRow(
                    title = item.todo,
                    checked = item.completed,
                    modifier = Modifier.clickable {
                        onTodoClick(item.id)
                    }
                )
            }
        }
    }
}

@Preview(showSystemUi = true, showBackground = false)
@Composable
private fun TodoScreenPreview() {
    TodoScreen()
}