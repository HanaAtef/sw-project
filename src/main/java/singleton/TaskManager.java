/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package singleton;

import java.util.ArrayList;
import model.Task;
import proxy.DatabaseAccess;

public class TaskManager {

    private static TaskManager instance;  
    private ArrayList<Task> tasks;        
    private DatabaseAccess db;            

    private TaskManager() {
        tasks = new ArrayList<>();
        db = new DatabaseAccess();
    }

    public static TaskManager getInstance() {
        if (instance == null) {
            instance = new TaskManager();
        }
        return instance;
    }

    public void addTask(Task task) {
        tasks.add(task);
        db.saveTask(task);  
        System.out.println("Task Added: " + task.getTitle());
    }

    public ArrayList<Task> getTasks() {
        return tasks;
    }

    public void printTasks() {
        System.out.println("Tasks List:");
        for (Task t : tasks) {
            System.out.println("- " + t.getTitle());
        }
    }
}

