/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package theme;

import javax.swing.*;
import java.awt.*;

public class AppTheme {

    // 🎨 Colors
    public static final Color BG = new Color(245, 247, 250);
    public static final Color PRIMARY = new Color(52, 152, 219);
    public static final Color TEXT_DARK = new Color(44, 62, 80);
    public static final Color BORDER = new Color(200, 200, 200);

    // 🔤 Fonts
    public static final Font TITLE_FONT =
            new Font("Segoe UI", Font.BOLD, 20);

    public static final Font NORMAL_FONT =
            new Font("Segoe UI", Font.PLAIN, 13);

    // 🎯 Style Button
    public static void styleButton(JButton btn) {
        btn.setBackground(PRIMARY);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(NORMAL_FONT);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
    }

    // 🎯 Style TextField
    public static void styleTextField(JTextField txt) {
        txt.setFont(NORMAL_FONT);
        txt.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
    }

    // 🎯 Style TextArea
    public static void styleTextArea(JTextArea area) {
        area.setFont(NORMAL_FONT);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));
    }

    // 🎯 Style Panel
    public static void stylePanel(JPanel panel) {
        panel.setBackground(BG);
    }

    // 🎯 Style Label
    public static void styleLabel(JLabel lbl) {
        lbl.setFont(NORMAL_FONT);
        lbl.setForeground(TEXT_DARK);
    }

    // 🎯 Style Header Label
    public static void styleHeader(JLabel lbl) {
        lbl.setFont(TITLE_FONT);
        lbl.setForeground(TEXT_DARK);
    }
}

