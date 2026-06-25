package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import models.Assessment;
import services.AssessmentService;
import utils.AppTheme;
import utils.DialogUtils;

public class AssessmentPanel extends JFrame
        implements ActionListener {

    private JButton addButton;
    private JButton viewButton;

    private AssessmentService service =
            new AssessmentService();

    public AssessmentPanel() {

        setTitle("Assessment Panel");

        setSize(550, 420);

        setLayout(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE);

        // Apply Theme
        getContentPane().setBackground(
                AppTheme.ASSESSMENT_BACKGROUND);

        // Title
        JLabel title =
                new JLabel(
                "Assessment Management");

        title.setBounds(
                110, 30,
                350, 40);

        title.setFont(
                AppTheme.TITLE_FONT);

        title.setForeground(
                AppTheme.TEXT);

        add(title);

        // Add Assessment Button
        addButton =
                new JButton(
                "Add Assessment");

        addButton.setBounds(
                150, 110,
                220, 45);

        addButton.setBackground(
                AppTheme.BUTTON);

        addButton.setForeground(
                Color.WHITE);

        addButton.setFont(
                AppTheme.BUTTON_FONT);

        addButton.addActionListener(this);

        add(addButton);

        // View Analytics Button
        viewButton =
                new JButton(
                "View Results & Analytics");

        viewButton.setBounds(
                150, 190,
                220, 45);

        viewButton.setBackground(
                AppTheme.BUTTON);

        viewButton.setForeground(
                Color.WHITE);

        viewButton.setFont(
                AppTheme.BUTTON_FONT);

        viewButton.addActionListener(this);

        add(viewButton);

        setLocationRelativeTo(null);

        setVisible(true);
    }

    @Override
    public void actionPerformed(
            ActionEvent e) {

        // Add Assessment
        if(e.getSource() == addButton) {

            try {

                int assessmentId =
                        Integer.parseInt(
                        DialogUtils.showInputDialog(
                        this,
                        "Enter Assessment ID"));

                int studentId =
                        Integer.parseInt(
                        DialogUtils.showInputDialog(
                        this,
                        "Enter Student ID"));

                int courseId =
                        Integer.parseInt(
                        DialogUtils.showInputDialog(
                        this,
                        "Enter Course ID"));

                String type =
                        DialogUtils.showInputDialog(
                        this,
                        "Enter Assessment Type");

                double score =
                        Double.parseDouble(
                        DialogUtils.showInputDialog(
                        this,
                        "Enter Score"));

                Assessment assessment =
                        new Assessment(
                                assessmentId,
                                studentId,
                                courseId,
                                type,
                                score);

                service.addAssessment(
                        assessment);

                JOptionPane.showMessageDialog(
                        this,
                        "Assessment Added Successfully");

            } catch(Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Input");
            }
        }

        // View Results & Analytics
        else if(e.getSource()
                == viewButton) {

            StringBuilder data =
                    new StringBuilder();

            data.append(
            "========== RESULTS & ANALYTICS ==========\n\n");

            if(service.getAssessments()
                    .isEmpty()) {

                data.append(
                "No Assessments Available");

            } else {

                for(Assessment a :
                        service.getAssessments()) {

                    data.append(
                    "Assessment ID : ")
                    .append(a.getAssessmentId())
                    .append("\n");

                    data.append(
                    "Student ID : ")
                    .append(a.getStudentId())
                    .append("\n");

                    data.append(
                    "Course ID : ")
                    .append(a.getCourseId())
                    .append("\n");

                    data.append(
                    "Type : ")
                    .append(a.getAssessmentType())
                    .append("\n");

                    data.append(
                    "Score : ")
                    .append(a.getScore())
                    .append("\n");

                    data.append(
                    "Performance : ");

                    if(a.getScore() >= 90) {

                        data.append(
                        "Excellent");

                    } else if(a.getScore() >= 75) {

                        data.append(
                        "Good");

                    } else if(a.getScore() >= 50) {

                        data.append(
                        "Average");

                    } else {

                        data.append(
                        "Needs Improvement");
                    }

                    data.append(
                    "\n---------------------------------\n\n");
                }
            }

            JTextArea textArea =
                    new JTextArea(
                            data.toString());

            textArea.setEditable(false);

            textArea.setFont(
                    new Font(
                            "Monospaced",
                            Font.PLAIN,
                            14));

            textArea.setBackground(
                    AppTheme.OUTPUT_BACKGROUND);

            textArea.setForeground(
                    AppTheme.TEXT);

            textArea.setCaretColor(
                    AppTheme.TEXT);

            textArea.setLineWrap(true);

            textArea.setWrapStyleWord(true);

            JScrollPane scrollPane =
                    new JScrollPane(
                            textArea);

            scrollPane.setPreferredSize(
                    new Dimension(
                            700,
                            450));

            scrollPane.setBackground(
                    AppTheme.OUTPUT_BACKGROUND);

            scrollPane.getViewport()
                    .setBackground(
                            AppTheme.OUTPUT_BACKGROUND);

            scrollPane.setOpaque(true);

            scrollPane.getViewport()
                    .setOpaque(true);

            scrollPane.setVerticalScrollBarPolicy(
                    JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

            scrollPane.setHorizontalScrollBarPolicy(
                    JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

            JOptionPane.showMessageDialog(
                    this,
                    scrollPane,
                    "Results & Analytics",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }
}