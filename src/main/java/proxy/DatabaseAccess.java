/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proxy;

import model.Task;

public class DatabaseAccess {

    private DatabaseProxy proxy;

    public DatabaseAccess() {
        proxy = new DatabaseProxy();
    }

    public void saveTask(Task task) {
        proxy.save(task);
    }
}
