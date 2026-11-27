package com.example.myapplication.ui.theme.Screen

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.ui.theme.components.SaveButton
import com.example.myapplication.ui.theme.components.TodoActive
import com.example.myapplication.ui.theme.viewModule.TodoViewModel

@Composable
fun ReviewScreen(
    todoId: String,
    initialTodoText: String,
    initialCompleted: Boolean,
    onNavigateBack: () -> Unit,
    todoViewModel: TodoViewModel = viewModel(),
    modifier: Modifier = Modifier
) {
    var todoText by remember { mutableStateOf(initialTodoText) }
    var isCompleted by remember { mutableStateOf(initialCompleted) }

    val updateSuccess by todoViewModel.updateSuccess.collectAsStateWithLifecycle()
    val errorMessage by todoViewModel.errorMessage.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(updateSuccess) {
        if (updateSuccess) {
            todoViewModel.resetUpdateState()
            onNavigateBack()
        }
    }

    LaunchedEffect(errorMessage) {
        errorMessage?.let { msg ->
            Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
            todoViewModel.resetUpdateState()
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 25.dp)
    ) {
        Spacer(modifier = Modifier.height(60.dp))

        TodoActive(
            value = todoText,
            onValueChange = { todoText = it },
            checked = isCompleted,
            onCheckedChange = { isCompleted = it },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        SaveButton(
            text = "Save",
            onClick = {
                val trimmedText = todoText.trim()
                if (trimmedText.isEmpty()) {
                    Toast.makeText(context, "Текст задачи не может быть пустым", Toast.LENGTH_SHORT).show()
                    return@SaveButton
                }

                val isChanged = (trimmedText != initialTodoText) || (isCompleted != initialCompleted)
                if (isChanged) {
                    todoViewModel.updateTodo(
                        id = todoId,
                        newTitle = trimmedText,
                        newCompleted = isCompleted
                    )
                } else {
                    onNavigateBack()
                }
            },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun ReviewScreenPreview() {
    ReviewScreen(
        todoId = "1",
        initialTodoText = "Sales",
        initialCompleted = true,
        onNavigateBack = {}
    )
}