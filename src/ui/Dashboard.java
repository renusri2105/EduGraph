package ui;

import utils.AppTheme;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Dashboard extends JFrame
        implements ActionListener {

    JButton studentButton;
    JButton courseButton;
    JButton recommendationButton;
    JButton assessmentButton;

    public Dashboard() {

        setTitle(
                "EduGraph Dashboard");

        setSize(
                700,
                500);

        setLayout(null);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(
                AppTheme.DASHBOARD_BACKGROUND);

        // Title
        JLabel title =
                new JLabel(
                        "EDUGRAPH DASHBOARD");

        title.setBounds(
                170,
                40,
                400,
                40);

        title.setForeground(
                AppTheme.TEXT);

        title.setFont(
                AppTheme.TITLE_FONT);

        add(title);

        // Student Button
        studentButton =
                new JButton(
                        "Student Panel");

        studentButton.setBounds(
                240,
                110,
                220,
                45);

        studentButton.setBackground(
                AppTheme.BUTTON);

        studentButton.setForeground(
                Color.WHITE);

        studentButton.setFont(
                AppTheme.LABEL_FONT);

        studentButton.addActionListener(
                this);

        add(studentButton);

        // Course Button
        courseButton =
                new JButton(
                        "Course Panel");

        courseButton.setBounds(
                240,
                180,
                220,
                45);

        courseButton.setBackground(
                AppTheme.BUTTON);

        courseButton.setForeground(
                Color.WHITE);

        courseButton.setFont(
                AppTheme.LABEL_FONT);

        courseButton.addActionListener(
                this);

        add(courseButton);

        // Recommendation Button
        recommendationButton =
                new JButton(
                        "Recommendation Panel");

        recommendationButton.setBounds(
                240,
                250,
                220,
                45);

        recommendationButton.setBackground(
                AppTheme.BUTTON);

        recommendationButton.setForeground(
                Color.WHITE);

        recommendationButton.setFont(
                AppTheme.LABEL_FONT);

        recommendationButton.addActionListener(
                this);

        add(recommendationButton);

        // Assessment Button
        assessmentButton =
                new JButton(
                        "Assessment & Analytics");

        assessmentButton.setBounds(
                240,
                320,
                220,
                45);

        assessmentButton.setBackground(
                AppTheme.BUTTON);

        assessmentButton.setForeground(
                Color.WHITE);

        assessmentButton.setFont(
                AppTheme.LABEL_FONT);

        assessmentButton.addActionListener(
                this);

        add(assessmentButton);

        setLocationRelativeTo(null);

        setVisible(true);
    }

    @Override
    public void actionPerformed(
            ActionEvent e) {

        if(e.getSource()
                == studentButton) {

            new StudentPanel();

        }
        else if(e.getSource()
                == courseButton) {

            new CoursePanel();

        }
        else if(e.getSource()
                == recommendationButton) {

            new RecommendationPanel();

        }
        else if(e.getSource()
                == assessmentButton) {

            new AssessmentPanel();
        }
    }
}