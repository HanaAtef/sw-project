/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import model.User;

import javax.swing.*;
import java.awt.*;

public class MainUI extends JFrame {
    Color bg = new Color(245, 247, 250);
Color primary = new Color(52, 152, 219);
Color textDark = new Color(44, 62, 80);

Font titleFont = new Font("Segoe UI", Font.BOLD, 16);
Font normalFont = new Font("Segoe UI", Font.PLAIN, 13);


    private final User currentUser;

    public MainUI(User currentUser) {
        this.currentUser = currentUser;

        setTitle("Task Management - Main");
        setSize(420, 260);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(bg);


        JLabel welcome = new JLabel("Welcome, " + currentUser.getName(), SwingConstants.CENTER);
        welcome.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));
        add(welcome, BorderLayout.NORTH);

        JPanel buttons = new JPanel(new GridLayout(3, 1, 10, 10));
        buttons.setBorder(BorderFactory.createEmptyBorder(10, 40, 20, 40));

        JButton btnAddTask = new JButton("Add Task");
        JButton btnViewTasks = new JButton("View Tasks");
        JButton btnCloneTask = new JButton("Clone Task");

        btnAddTask.addActionListener(e -> new AddTaskUI().setVisible(true));
        btnViewTasks.addActionListener(e -> new TaskListUI().setVisible(true));
        btnCloneTask.addActionListener(e -> new CloneTaskUI().setVisible(true));

        buttons.add(btnAddTask);
        buttons.add(btnViewTasks);
        buttons.add(btnCloneTask);

        add(buttons, BorderLayout.CENTER);
    }
}

