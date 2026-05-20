/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package builder;

import factory.TaskFactory;
import factory.TaskType;
import model.Task;

public class TaskBuilder {

    private TaskType type;
    private String title;
    private String description;
    private String priority;

    public TaskBuilder setType(TaskType type) {
        this.type = type;
        return this;
    }

    public TaskBuilder setTitle(String title) {
        this.title = title;
        return this;
    }

    public TaskBuilder setDescription(String description) {
        this.description = description;
        return this;
    }

    public TaskBuilder setPriority(String priority) {
        this.priority = priority;
        return this;
    }

    public Task build() {
        Task task = TaskFactory.createTask(type, title, description);

        if (task instanceof BuiltTask) {
            ((BuiltTask) task).setPriority(priority);
        }

        return task;
    }
}

