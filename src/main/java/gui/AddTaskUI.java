/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import builder.TaskBuilder;
import factory.TaskType;
import model.Task;
import singleton.NotificationSystem;
import singleton.TaskManager;

import javax.swing.*;
import java.awt.*;

public class AddTaskUI extends JFrame {
    Color bg = new Color(245, 247, 250);
Color primary = new Color(52, 152, 219);
Color textDark = new Color(44, 62, 80);

Font titleFont = new Font("Segoe UI", Font.BOLD, 16);
Font normalFont = new Font("Segoe UI", Font.PLAIN, 13);


    private JTextField txtTitle;
    private JTextArea txtDescription;
    private JComboBox<String> comboType;
    private JComboBox<String> comboPriority;

    public AddTaskUI() {
        setTitle("Add Task");
        setSize(520, 420);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(bg);


        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.fill = GridBagConstraints.HORIZONTAL;

        // Title
        c.gridx = 0; c.gridy = 0;
        form.add(new JLabel("Title:"), c);
        c.gridx = 1; c.gridy = 0;
        txtTitle = new JTextField();
        form.add(txtTitle, c);

        // Type
        c.gridx = 0; c.gridy = 1;
        form.add(new JLabel("Type:"), c);
        c.gridx = 1; c.gridy = 1;
        comboType = new JComboBox<>(new String[]{"BUG", "FEATURE", "IMPROVEMENT"});
        form.add(comboType, c);

        // Priority
        c.gridx = 0; c.gridy = 2;
        form.add(new JLabel("Priority:"), c);
        c.gridx = 1; c.gridy = 2;
        comboPriority = new JComboBox<>(new String[]{"Low", "Medium", "High"});
        form.add(comboPriority, c);

        // Description
        c.gridx = 0; c.gridy = 3;
        c.anchor = GridBagConstraints.NORTHWEST;
        form.add(new JLabel("Description:"), c);

        c.gridx = 1; c.gridy = 3;
        c.fill = GridBagConstraints.BOTH;
        c.weightx = 1;
        c.weighty = 1;
        txtDescription = new JTextArea(6, 20);
        JScrollPane scroll = new JScrollPane(txtDescription);
        form.add(scroll, c);

        add(form, BorderLayout.CENTER);

        JButton btnAdd = new JButton("Add Task");
        btnAdd.addActionListener(e -> addTask());
        JPanel bottom = new JPanel();
        bottom.add(btnAdd);
        add(bottom, BorderLayout.SOUTH);
    }

    private void addTask() {
        String title = txtTitle.getText().trim();
        String desc = txtDescription.getText().trim();

        if (title.isEmpty() || desc.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill Title and Description.");
            return;
        }

        Task task = new TaskBuilder()
                .setType(TaskType.valueOf(comboType.getSelectedItem().toString()))
                .setTitle(title)
                .setDescription(desc)
                .setPriority(comboPriority.getSelectedItem().toString())
                .build();

        TaskManager.getInstance().addTask(task);
        NotificationSystem.getInstance().notifyUser("Task Added Successfully!");

        JOptionPane.showMessageDialog(this, "Task added!");
        dispose();
    }
}

