/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proxy;

import model.Task;

public class RealDatabase {

    public void save(Task task) {
        System.out.println("Saving to REAL database: " + task.getTitle());
    }
}

