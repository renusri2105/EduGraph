package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import models.Student;
import models.Recommendation;
import services.StudentService;
import services.RecommendationService;
import utils.AppTheme;
import utils.DialogUtils;

public class RecommendationPanel
        extends JFrame
        implements ActionListener {

    JButton recommendButton;

    StudentService studentService =
            new StudentService();

    RecommendationService
            recommendationService =
            new RecommendationService();

    public RecommendationPanel() {

        setTitle(
                "Adaptive Recommendation");

        setSize(500, 400);

        setLayout(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(
                AppTheme.RECOMMENDATION_BACKGROUND);

        JLabel title =
                new JLabel(
                        "Adaptive Learning System");

        title.setBounds(
                85,
                40,
                350,
                40);

        title.setFont(
                AppTheme.TITLE_FONT);

        title.setForeground(
                AppTheme.TEXT);

        add(title);

        recommendButton =
                new JButton(
                        "Generate Recommendation");

        recommendButton.setBounds(
                110,
                160,
                260,
                45);

        recommendButton.setBackground(
                AppTheme.BUTTON);

        recommendButton.setForeground(
                Color.WHITE);

        recommendButton.setFont(
                AppTheme.BUTTON_FONT);

        recommendButton.addActionListener(
                this);

        add(recommendButton);

        setLocationRelativeTo(null);

        setVisible(true);
    }

    @Override
    public void actionPerformed(
            ActionEvent e) {

        if(e.getSource()
                == recommendButton) {

            try {

                int studentId =
                        Integer.parseInt(
                                DialogUtils.showInputDialog(
                                        this,
                                        "Enter Student ID"));

                Student student =
                        studentService.searchStudent(
                                studentId);

                if(student == null) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Student Not Found");

                    return;
                }

                Recommendation recommendation =
                        recommendationService
                                .generateRecommendation(
                                        student);

                JOptionPane.showMessageDialog(
                        this,
                        "===== ADAPTIVE RECOMMENDATION =====\n\n"
                                + recommendation);

            } catch(Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Input");
            }
        }
    }
}