package ru.labs.lab4

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class TaskViewModel(app: Application) : AndroidViewModel(app) {
    private val dao = AppDatabase.get(app).tasks()
    val tasks = dao.all()

    fun add(title: String) = viewModelScope.launch(Dispatchers.IO) {
        if (title.isNotBlank()) dao.insert(Task(title = title.trim()))
    }

    fun setDone(task: Task, done: Boolean) = viewModelScope.launch(Dispatchers.IO) {
        dao.update(task.copy(isDone = done))
    }

    fun delete(task: Task) = viewModelScope.launch(Dispatchers.IO) {
        dao.delete(task)
    }
}
