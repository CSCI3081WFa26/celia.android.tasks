
package edu.umn.cs.csci3081w.zhan9303.android.tasks.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tasks")
public class TaskEntity {

	@PrimaryKey(autoGenerate = true)
	private long id;

	private String title;
	private String description;

	// Deadline as Unix timestamp in milliseconds.
	// null means the task has no deadline.
	private Long deadline;

	private boolean completed;

	private long createdAt;
	private long updatedAt;

	// Room requires a no-argument constructor.
	public TaskEntity() {
		long now = System.currentTimeMillis();

		title = "";
		description = "";
		deadline = null;
		completed = false;
		createdAt = now;
		updatedAt = now;
	}

	public TaskEntity(String title, String description,
										Long deadline) {
		long now = System.currentTimeMillis();

		this.title = title;
		this.description = description;
		this.deadline = deadline;
		this.completed = false;
		this.createdAt = now;
		this.updatedAt = now;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Long getDeadline() {
		return deadline;
	}

	public void setDeadline(Long deadline) {
		this.deadline = deadline;
	}

	public boolean isCompleted() {
		return completed;
	}

	public void setCompleted(boolean completed) {
		this.completed = completed;
	}

	public long getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(long createdAt) {
		this.createdAt = createdAt;
	}

	public long getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(long updatedAt) {
		this.updatedAt = updatedAt;
	}
}
