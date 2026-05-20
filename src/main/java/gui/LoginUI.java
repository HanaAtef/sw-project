/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import factory.UserFactory;
import factory.UserRole;
import model.User;
import theme.AppTheme;


import javax.swing.*;
import java.awt.*;

public class LoginUI extends JFrame {



Font titleFont = new Font("Segoe UI", Font.BOLD, 16);
Font normalFont = new Font("Segoe UI", Font.PLAIN, 13);


    private JTextField txtName;
    private JComboBox<String> comboRole;
    private JButton btnLogin;

    public LoginUI() {
    setTitle("Login");
    setSize(360, 220);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);
    setLayout(new BorderLayout(10, 10));
    getContentPane().setBackground(AppTheme.BG);

    JLabel header = new JLabel("Task Management System", SwingConstants.CENTER);
    AppTheme.styleHeader(header);
    header.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    add(header, BorderLayout.NORTH);

    JPanel form = new JPanel(new GridLayout(2, 2, 10, 10));
    form.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));
    AppTheme.stylePanel(form);

    JLabel lblName = new JLabel("Name:");
    AppTheme.styleLabel(lblName);
    form.add(lblName);

    txtName = new JTextField();
    AppTheme.styleTextField(txtName);
    form.add(txtName);

    JLabel lblRole = new JLabel("Role:");
    AppTheme.styleLabel(lblRole);
    form.add(lblRole);

    comboRole = new JComboBox<>(new String[]{"ADMIN", "DEVELOPER", "TESTER"});
    comboRole.setFont(AppTheme.NORMAL_FONT);
    form.add(comboRole);

    add(form, BorderLayout.CENTER);

    btnLogin = new JButton("Login");
    AppTheme.styleButton(btnLogin);
    btnLogin.addActionListener(e -> login());

    JPanel bottom = new JPanel();
    AppTheme.stylePanel(bottom);
    bottom.add(btnLogin);

    add(bottom, BorderLayout.SOUTH);
}


    private void login() {
        String name = txtName.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter your name.");
            return;
        }

        UserRole role = UserRole.valueOf(comboRole.getSelectedItem().toString());
        User user = UserFactory.createUser(role, name);

        // optional test
        user.showRole();

        new MainUI(user).setVisible(true);
        dispose();
    }

    
}
