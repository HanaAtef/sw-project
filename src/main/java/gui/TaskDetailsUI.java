/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import model.Task;

import javax.swing.*;
import java.awt.*;

public class TaskDetailsUI extends JFrame {
    Color bg = new Color(245, 247, 250);
Color primary = new Color(52, 152, 219);
Color textDark = new Color(44, 62, 80);

Font titleFont = new Font("Segoe UI", Font.BOLD, 16);
Font normalFont = new Font("Segoe UI", Font.PLAIN, 13);


    public TaskDetailsUI(Task task) {
        setTitle("Task Details");
        setSize(420, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(bg);


        JLabel title = new JLabel("Title: " + task.getTitle());
        title.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        add(title, BorderLayout.NORTH);

        JTextArea desc = new JTextArea(task.getDescription());
        desc.setEditable(false);
        desc.setLineWrap(true);
        desc.setWrapStyleWord(true);

        add(new JScrollPane(desc), BorderLayout.CENTER);

        JButton close = new JButton("Close");
        close.addActionListener(e -> dispose());
        JPanel bottom = new JPanel();
        bottom.add(close);
        add(bottom, BorderLayout.SOUTH);
    }
}

