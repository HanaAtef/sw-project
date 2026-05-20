/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import model.Task;
import singleton.TaskManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class TaskListUI extends JFrame {
    Color bg = new Color(245, 247, 250);
Color primary = new Color(52, 152, 219);
Color textDark = new Color(44, 62, 80);

Font titleFont = new Font("Segoe UI", Font.BOLD, 16);
Font normalFont = new Font("Segoe UI", Font.PLAIN, 13);


    private JList<String> list;
    private DefaultListModel<String> model;

    public TaskListUI() {
        setTitle("Tasks List");
        setSize(420, 380);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(bg);


        model = new DefaultListModel<>();
        list = new JList<>(model);

        refreshList();

        list.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    openDetails();
                }
            }
        });

        add(new JScrollPane(list), BorderLayout.CENTER);

        JButton btnDetails = new JButton("Open Details");
        btnDetails.addActionListener(e -> openDetails());

        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.addActionListener(e -> refreshList());

        JPanel bottom = new JPanel();
        bottom.add(btnDetails);
        bottom.add(btnRefresh);
        add(bottom, BorderLayout.SOUTH);
    }

    private void refreshList() {
        model.clear();
        for (Task t : TaskManager.getInstance().getTasks()) {
            model.addElement(t.getTitle());
        }
    }

    private void openDetails() {
        int idx = list.getSelectedIndex();
        if (idx < 0) {
            JOptionPane.showMessageDialog(this, "Select a task first.");
            return;
        }
        Task task = TaskManager.getInstance().getTasks().get(idx);
        new TaskDetailsUI(task).setVisible(true);
    }
}
