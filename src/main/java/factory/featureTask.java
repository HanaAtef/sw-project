/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factory;

import model.Task;
import builder.BuiltTask;

public class featureTask extends BuiltTask {

    public featureTask(String title, String description) {
        super(title, description);
    }

    @Override
    public void showDetails() {
        System.out.println("[FEATURE] " + title + " - " + description);
    }
}
