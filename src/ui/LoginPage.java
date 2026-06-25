package ui;

import utils.AppTheme;

import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.*;

public class LoginPage extends JFrame implements ActionListener {

    private JLabel titleLabel;
    private JLabel usernameLabel;
    private JLabel passwordLabel;

    private JTextField usernameField;
    private JPasswordField passwordField;

    private JButton loginButton;
    private JButton eyeButton;

    public LoginPage() {

        setTitle("EduGraph Login");
        setSize(500, 400);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(
                AppTheme.LOGIN_BACKGROUND);

        // Title
        titleLabel = new JLabel(
                "EduGraph Login");

        titleLabel.setBounds(
                145,
                40,
                250,
                40);

        titleLabel.setForeground(
                AppTheme.TEXT);

        titleLabel.setFont(
                AppTheme.TITLE_FONT);

        add(titleLabel);

        // Username Label
        usernameLabel = new JLabel(
                "Username");

        usernameLabel.setBounds(
                90,
                120,
                100,
                30);

        usernameLabel.setForeground(
                AppTheme.TEXT);

        usernameLabel.setFont(
                AppTheme.LABEL_FONT);

        add(usernameLabel);

        // Username Field
        usernameField =
                new JTextField();

        usernameField.setBounds(
                190,
                120,
                180,
                35);

        usernameField.setFont(
                AppTheme.FIELD_FONT);

        add(usernameField);

        // Limit Username to 13 chars
        ((AbstractDocument)
                usernameField.getDocument())
                .setDocumentFilter(
                        new LengthFilter(13));

        // Password Label
        passwordLabel = new JLabel(
                "Password");

        passwordLabel.setBounds(
                90,
                180,
                100,
                30);

        passwordLabel.setForeground(
                AppTheme.TEXT);

        passwordLabel.setFont(
                AppTheme.LABEL_FONT);

        add(passwordLabel);

        // Password Field
        passwordField =
                new JPasswordField();

        passwordField.setBounds(
                190,
                180,
                145,
                35);

        passwordField.setFont(
                AppTheme.FIELD_FONT);

        add(passwordField);

        // Limit Password to 13 chars
        ((AbstractDocument)
                passwordField.getDocument())
                .setDocumentFilter(
                        new LengthFilter(13));

        // Eye Button
        eyeButton =
                new JButton("👁");

        eyeButton.setBounds(
                335,
                180,
                35,
                35);

        eyeButton.setFocusPainted(false);

        eyeButton.addActionListener(
                e -> {

                    if(passwordField
                            .getEchoChar()
                            == (char)0) {

                        passwordField
                                .setEchoChar('•');

                    } else {

                        passwordField
                                .setEchoChar(
                                        (char)0);
                    }
                });

        add(eyeButton);

        // Login Button
        loginButton =
                new JButton("Login");

        loginButton.setBounds(
                190,
                250,
                120,
                40);

        loginButton.setBackground(
                AppTheme.BUTTON);

        loginButton.setForeground(
                Color.WHITE);

        loginButton.setFont(
                AppTheme.BUTTON_FONT);

        loginButton.setFocusPainted(
                false);

        loginButton.addActionListener(
                this);

        add(loginButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(
            ActionEvent e) {

        String username =
                usernameField.getText();

        String password =
                String.valueOf(
                        passwordField
                                .getPassword());

        // Username Validation
        String usernamePattern =
                "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{6,}$";

        // Password Validation
        String passwordPattern =
                "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{10,}$";

        if (!username.matches(
                usernamePattern)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Username\n\n" +
                    "Username must contain:\n" +
                    "• Minimum 6 characters\n" +
                    "• Uppercase letter\n" +
                    "• Lowercase letter\n" +
                    "• Number",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);

            return;
        }

        if (!password.matches(
                passwordPattern)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Password\n\n" +
                    "Password must contain:\n" +
                    "• Minimum 10 characters\n" +
                    "• Uppercase letter\n" +
                    "• Lowercase letter\n" +
                    "• Number\n" +
                    "• Special Symbol",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);

            return;
        }

        JOptionPane.showMessageDialog(
                this,
                "Login Successful!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE);

        new Dashboard();

        dispose();
    }

    public static void main(
            String[] args) {

        SwingUtilities.invokeLater(
                () -> new LoginPage());
    }

    // Length Filter Class
    class LengthFilter
            extends DocumentFilter {

        private int limit;

        public LengthFilter(
                int limit) {

            this.limit = limit;
        }

        @Override
        public void insertString(
                FilterBypass fb,
                int offset,
                String string,
                AttributeSet attr)
                throws BadLocationException {

            if (fb.getDocument()
                    .getLength()
                    + string.length()
                    <= limit) {

                super.insertString(
                        fb,
                        offset,
                        string,
                        attr);
            }
        }

        @Override
        public void replace(
                FilterBypass fb,
                int offset,
                int length,
                String text,
                AttributeSet attrs)
                throws BadLocationException {

            if (fb.getDocument()
                    .getLength()
                    - length
                    + text.length()
                    <= limit) {

                super.replace(
                        fb,
                        offset,
                        length,
                        text,
                        attrs);
            }
        }
    }
}