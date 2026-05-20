/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import model.Task;
import prototype.TaskCloneManager;
import singleton.NotificationSystem;
import singleton.TaskManager;

import javax.swing.*;
import java.awt.*;

public class CloneTaskUI extends JFrame {
    Color bg = new Color(245, 247, 250);
Color primary = new Color(52, 152, 219);
Color textDark = new Color(44, 62, 80);

Font titleFont = new Font("Segoe UI", Font.BOLD, 16);
Font normalFont = new Font("Segoe UI", Font.PLAIN, 13);


    private JList<String> list;
    private DefaultListModel<String> model;

    public CloneTaskUI() {
        setTitle("Clone Task (Prototype)");
        setSize(420, 380);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(bg);


        model = new DefaultListModel<>();
        list = new JList<>(model);
        refreshList();

        add(new JScrollPane(list), BorderLayout.CENTER);

        JButton btnClone = new JButton("Clone Selected Task");
        btnClone.addActionListener(e -> cloneSelected());

        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.addActionListener(e -> refreshList());

        JPanel bottom = new JPanel();
        bottom.add(btnClone);
        bottom.add(btnRefresh);
        add(bottom, BorderLayout.SOUTH);
    }

    private void refreshList() {
        model.clear();
        for (Task t : TaskManager.getInstance().getTasks()) {
            model.addElement(t.getTitle());
        }
    }

    private void cloneSelected() {
        int idx = list.getSelectedIndex();
        if (idx < 0) {
            JOptionPane.showMessageDialog(this, "Select a task first.");
            return;
        }

        Task original = TaskManager.getInstance().getTasks().get(idx);
        TaskCloneManager cm = new TaskCloneManager();
        Task cloned = cm.cloneTask(original);

        TaskManager.getInstance().addTask(cloned);
        NotificationSystem.getInstance().notifyUser("Task Cloned Successfully!");

        JOptionPane.showMessageDialog(this, "Task cloned and added!");
        refreshList();
    }
}

