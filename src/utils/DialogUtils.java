package utils;

import javax.swing.*;
import java.awt.*;

public class DialogUtils {

    public static String showInputDialog(
            Component parent,
            String message) {

        JPanel panel =
                new JPanel();

        panel.setBackground(
                AppTheme.INPUT_BACKGROUND);

        panel.setLayout(
                new GridLayout(
                        2,
                        1,
                        5,
                        5));

        JLabel label =
                new JLabel(
                        message);

        label.setForeground(
                Color.WHITE);

        label.setFont(
                AppTheme.LABEL_FONT);

        JTextField field =
                new JTextField();

        field.setFont(
                AppTheme.FIELD_FONT);

        field.setBackground(
                new Color(
                        40,
                        40,
                        70));

        field.setForeground(
                Color.WHITE);

        field.setCaretColor(
                Color.WHITE);

        field.setOpaque(true);

        panel.add(label);

        panel.add(field);

        UIManager.put(
                "OptionPane.background",
                AppTheme.INPUT_BACKGROUND);

        UIManager.put(
                "Panel.background",
                AppTheme.INPUT_BACKGROUND);

        UIManager.put(
                "OptionPane.messageForeground",
                Color.WHITE);

        int result =
                JOptionPane.showConfirmDialog(
                        parent,
                        panel,
                        "EduGraph Input",
                        JOptionPane.OK_CANCEL_OPTION,
                        JOptionPane.PLAIN_MESSAGE);

        if(result ==
                JOptionPane.OK_OPTION) {

            return field.getText();
        }

        return "";
    }
}