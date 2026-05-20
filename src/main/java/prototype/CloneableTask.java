/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prototype;

import model.Task;

public abstract class CloneableTask extends Task {

    public CloneableTask(String title, String description) {
        super(title, description);
    }

    @Override
    public Task clone() {
        return super.clone();
    }
}

