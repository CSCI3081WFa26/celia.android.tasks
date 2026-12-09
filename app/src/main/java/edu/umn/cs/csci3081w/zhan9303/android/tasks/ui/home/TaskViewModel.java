
package edu.umn.cs.csci3081w.zhan9303.android.tasks.ui.home;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

import edu.umn.cs.csci3081w.zhan9303.android.tasks.data.TaskEntity;
import edu.umn.cs.csci3081w.zhan9303.android.tasks.data.TaskRepository;

public class TaskViewModel extends AndroidViewModel {

	private final TaskRepository repository;
	private final LiveData<List<TaskEntity>> allTasks;

	public TaskViewModel(@NonNull Application application) {
		super(application);

		repository = new TaskRepository(application);
		allTasks = repository.getAllTasks();
	}

	public LiveData<List<TaskEntity>> getAllTasks() {
		return allTasks;
	}

	public void addTask(String title,
											String description,
											Long deadline) {

		if (title == null || title.trim().isEmpty()) {
			return;
		}

		TaskEntity task = new TaskEntity(
				title.trim(),
				description == null ? "" : description.trim(),
				deadline
		);

		repository.insertTask(task);
	}

	public void updateTask(TaskEntity task) {
		if (task != null) {
			repository.updateTask(task);
		}
	}

	public void toggleTaskCompleted(TaskEntity task) {
		if (task == null) {
			return;
		}

		task.setCompleted(!task.isCompleted());
		repository.updateTask(task);
	}

	public void deleteTask(TaskEntity task) {
		if (task != null) {
			repository.deleteTask(task);
		}
	}

	public void deleteAllTasks() {
		repository.deleteAllTasks();
	}
}
