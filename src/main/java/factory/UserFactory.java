/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factory;

import model.Admin;
import model.Developer;
import model.Tester;
import model.User;

public class UserFactory {

    public static User createUser(UserRole role, String name) {

        switch (role) {
            case ADMIN:
                return new Admin(name);
            case DEVELOPER:
                return new Developer(name);
            case TESTER:
                return new Tester(name);
            default:
                return null;
        }
    }
}
