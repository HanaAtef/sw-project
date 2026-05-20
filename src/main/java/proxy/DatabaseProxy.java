/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proxy;

import model.Task;

public class DatabaseProxy {

    private RealDatabase realDb;

    public DatabaseProxy() {
        realDb = new RealDatabase();
    }

    public void save(Task task) {
        System.out.println("Proxy check... Access granted");
        realDb.save(task);
    }
}

