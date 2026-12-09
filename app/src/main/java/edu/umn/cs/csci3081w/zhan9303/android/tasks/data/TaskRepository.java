
package edu.umn.cs.csci3081w.zhan9303.android.tasks.data;

import android.content.Context;

import androidx.lifecycle.LiveData;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TaskRepository {

	private final TaskDao taskDao;
	private final LiveData<List<TaskEntity>> allTasks;

	private final ExecutorService databaseExecutor =
			Executors.newSingleThreadExecutor();

	public TaskRepository(Context context) {
		TaskDatabase database =
				TaskDatabase.getInstance(context);

		taskDao = database.taskDao();
		allTasks = taskDao.getAllTasks();
	}

	public LiveData<List<TaskEntity>> getAllTasks() {
		return allTasks;
	}

	public LiveData<TaskEntity> getTaskById(long taskId) {
		return taskDao.getTaskById(taskId);
	}

	public void insertTask(TaskEntity task) {
		databaseExecutor.execute(() -> {
			taskDao.insertTask(task);
		});
	}

	public void updateTask(TaskEntity task) {
		databaseExecutor.execute(() -> {
			task.setUpdatedAt(System.currentTimeMillis());
			taskDao.updateTask(task);
		});
	}

	public void deleteTask(TaskEntity task) {
		databaseExecutor.execute(() -> {
			taskDao.deleteTask(task);
		});
	}

	public void deleteAllTasks() {
		databaseExecutor.execute(() -> {
			taskDao.deleteAllTasks();
		});
	}
}
