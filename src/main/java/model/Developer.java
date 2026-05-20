/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class Developer extends User {

    public Developer(String name) {
        super(name);
    }

    @Override
    public void showRole() {
        System.out.println(name + " is a DEVELOPER");
    }
}

