/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */


package com.mycompany.swproject;

import singleton.TaskManager;
import singleton.NotificationSystem;
import factory.TaskFactory;
import factory.TaskType;
import model.Task;
import factory.UserFactory;
import factory.UserRole;
import model.User;
import builder.BuiltTask;
import builder.TaskBuilder;
import prototype.TaskCloneManager;
import javax.swing.UIManager;



public class Swproject {

    public static void main(String[] args) {
         try {
        for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
            if ("Nimbus".equals(info.getName())) {
                UIManager.setLookAndFeel(info.getClassName());
                break;
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
    }

    new gui.LoginUI().setVisible(true);

        TaskManager manager = TaskManager.getInstance();
        NotificationSystem notify = NotificationSystem.getInstance();

        Task bug = TaskFactory.createTask(TaskType.BUG, "Fix Login Bug", "App crashes on login");
        Task feature = TaskFactory.createTask(TaskType.FEATURE, "Add Search", "Add search bar");

        manager.addTask(bug);
        manager.addTask(feature);

        manager.printTasks();

        notify.notifyUser("All tasks processed successfully!");
        
        // Test User Factory
System.out.println("\n--- User Factory Test ---");

User u1 = UserFactory.createUser(UserRole.ADMIN, "Hana");
User u2 = UserFactory.createUser(UserRole.DEVELOPER, "Omar");
User u3 = UserFactory.createUser(UserRole.TESTER, "Mona");

u1.showRole();
u2.showRole();
u3.showRole();


System.out.println("\n--- Builder Pattern Test ---");

Task builtTask = new TaskBuilder()
        .setType(TaskType.BUG)
        .setTitle("Builder Bug")
        .setDescription("Created using Builder")
        .setPriority("High")
        .build();

manager.addTask(builtTask);


System.out.println("\n--- Prototype Pattern Test ---");

TaskCloneManager cloneManager = new TaskCloneManager();

Task original = manager.getTasks().get(0);
Task cloned = cloneManager.cloneTask(original);

manager.addTask(cloned);

    }
    
}
