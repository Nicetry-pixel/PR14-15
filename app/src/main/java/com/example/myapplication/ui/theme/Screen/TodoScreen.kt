package com.example.myapplication.ui.theme.Screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.ui.theme.components.TodoSwitchRow
import com.example.myapplication.ui.theme.viewModule.LoginViewModule
import com.example.myapplication.ui.theme.viewModule.TodoViewModel

@Composable
fun TodoScreen(modifier: Modifier = Modifier, getTodosViewModel: TodoViewModel = viewModel())
{
    LaunchedEffect(Unit){
        getTodosViewModel.loadTodo()
    }
    Column(
        modifier = Modifier.padding(20.dp).fillMaxSize()
    ) {
        Spacer(modifier = Modifier.height(50.dp))
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(18.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(getTodosViewModel.todoo) { item ->
                TodoSwitchRow( title = item.todo, checked = item.completed, onCheckedChange =  {}, id = item.id)
            }
        }
    }
}

@Preview(showSystemUi = true, showBackground = false)
@Composable
private fun TodoScreenPreview() {
    TodoScreen()
}