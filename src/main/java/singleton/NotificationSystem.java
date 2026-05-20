/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package singleton;

public class NotificationSystem {

    private static NotificationSystem instance;

    private NotificationSystem() { }

    public static NotificationSystem getInstance() {
        if (instance == null) {
            instance = new NotificationSystem();
        }
        return instance;
    }

    public void notifyUser(String message) {
        System.out.println("[NOTIFICATION] " + message);
    }
}

