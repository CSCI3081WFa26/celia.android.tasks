
package edu.umn.cs.csci3081w.zhan9303.android.tasks.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface TaskDao {

	// Observe all tasks.
	@Query("SELECT * FROM tasks " +
			"ORDER BY completed ASC, " +
			"CASE WHEN deadline IS NULL THEN 1 ELSE 0 END, " +
			"deadline ASC, createdAt DESC")
	LiveData<List<TaskEntity>> getAllTasks();

	// Observe one task by its ID.
	@Query("SELECT * FROM tasks WHERE id = :taskId")
	LiveData<TaskEntity> getTaskById(long taskId);

	// Insert a new task.
	@Insert
	long insertTask(TaskEntity task);

	// Update an existing task.
	@Update
	int updateTask(TaskEntity task);

	// Delete a task.
	@Delete
	int deleteTask(TaskEntity task);

	// Delete all tasks.
	@Query("DELETE FROM tasks")
	int deleteAllTasks();
}
