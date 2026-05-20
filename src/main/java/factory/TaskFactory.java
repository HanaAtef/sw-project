/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factory;

import model.Task;

public class TaskFactory {

    public static Task createTask(TaskType type, String title, String description) {

        switch (type) {
            case BUG:
                return new BugTask(title, description);

            case FEATURE:
                return new featureTask(title, description);

            case IMPROVEMENT:
                return new ImprovementTask(title, description);

            default:
                return null;
        }
    }
}
