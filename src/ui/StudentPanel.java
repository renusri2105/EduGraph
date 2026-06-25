package ui;

import javax.swing.*;
import java.awt.event.*;

import models.Student;
import services.StudentService;
import utils.AppTheme;
import utils.DialogUtils;

public class StudentPanel extends JFrame
        implements ActionListener {

    JButton addButton;
    JButton viewButton;
    JButton deleteButton;

    StudentService service =
            new StudentService();

    public StudentPanel() {

        setTitle("Student Panel");

        setSize(500, 400);

        setLayout(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(
                AppTheme.STUDENT_BACKGROUND);

        JLabel title =
                new JLabel(
                        "Student Management");

        title.setBounds(
                130,
                30,
                250,
                40);

        title.setFont(
                AppTheme.TITLE_FONT);

        title.setForeground(
                AppTheme.TEXT);

        add(title);

        // Add Button
        addButton =
                new JButton(
                        "Add Student");

        addButton.setBounds(
                150,
                100,
                180,
                40);

        addButton.setBackground(
                AppTheme.BUTTON);

        addButton.setForeground(
                AppTheme.TEXT);

        addButton.setFont(
                AppTheme.BUTTON_FONT);

        addButton.addActionListener(
                this);

        add(addButton);

        // View Button
        viewButton =
                new JButton(
                        "View Students");

        viewButton.setBounds(
                150,
                170,
                180,
                40);

        viewButton.setBackground(
                AppTheme.BUTTON);

        viewButton.setForeground(
                AppTheme.TEXT);

        viewButton.setFont(
                AppTheme.BUTTON_FONT);

        viewButton.addActionListener(
                this);

        add(viewButton);

        // Delete Button
        deleteButton =
                new JButton(
                        "Delete Student");

        deleteButton.setBounds(
                150,
                240,
                180,
                40);

        deleteButton.setBackground(
                AppTheme.BUTTON);

        deleteButton.setForeground(
                AppTheme.TEXT);

        deleteButton.setFont(
                AppTheme.BUTTON_FONT);

        deleteButton.addActionListener(
                this);

        add(deleteButton);

        setLocationRelativeTo(null);

        setVisible(true);
    }

    @Override
    public void actionPerformed(
            ActionEvent e) {

        // ADD STUDENT
        if (e.getSource()
                == addButton) {

            try {

                int id =
                        Integer.parseInt(
                                DialogUtils.showInputDialog(
                                        this,
                                        "Enter Student ID"));

                String name =
                        DialogUtils.showInputDialog(
                                this,
                                "Enter Student Name");

                int age =
                        Integer.parseInt(
                                DialogUtils.showInputDialog(
                                        this,
                                        "Enter Age"));

                String course =
                        DialogUtils.showInputDialog(
                                this,
                                "Enter Course");

                double marks =
                        Double.parseDouble(
                                DialogUtils.showInputDialog(
                                        this,
                                        "Enter Marks"));

                Student student =
                        new Student(
                                id,
                                name,
                                age,
                                course,
                                marks);

                boolean added =
                        service.addStudent(
                                student);

                if (added) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Student Added Successfully");

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Student ID or Name Already Exists",
                            "Duplicate Entry",
                            JOptionPane.ERROR_MESSAGE);
                }

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Input");
            }
        }

        // VIEW STUDENTS
        else if (e.getSource()
                == viewButton) {

            StringBuilder data =
                    new StringBuilder();

            if(service.getStudents()
                    .isEmpty()) {

                data.append(
                        "No Students Available");

            } else {

                for (Student s :
                        service.getStudents()) {

                    data.append(
                            "====================\n");

                    data.append(
                            "Student Profile\n");

                    data.append(
                            "====================\n");

                    data.append(
                            "Student ID : ")
                            .append(
                                    s.getStudentId())
                            .append("\n");

                    data.append(
                            "Name : ")
                            .append(
                                    s.getStudentName())
                            .append("\n");

                    data.append(
                            "Age : ")
                            .append(
                                    s.getAge())
                            .append("\n");

                    data.append(
                            "Course : ")
                            .append(
                                    s.getCourse())
                            .append("\n");

                    data.append(
                            "Marks : ")
                            .append(
                                    s.getMarks())
                            .append("\n");

                    data.append(
                            "Performance : ")
                            .append(
                                    s.getPerformance())
                            .append("\n");

                    data.append(
                            "Learning Progress : ")
                            .append(
                                    s.getProgress())
                            .append("%\n\n");
                }
            }

            JTextArea textArea =
                    new JTextArea(
                            data.toString());

            textArea.setEditable(
                    false);

            textArea.setBackground(
                    AppTheme.OUTPUT_BACKGROUND);

            textArea.setForeground(
                    AppTheme.TEXT);

            textArea.setCaretColor(
                    AppTheme.TEXT);

            textArea.setFont(
                    AppTheme.BUTTON_FONT);

            textArea.setLineWrap(
                    true);

            textArea.setWrapStyleWord(
                    true);

            JScrollPane scrollPane =
                    new JScrollPane(
                            textArea);

            scrollPane.setPreferredSize(
                    new java.awt.Dimension(
                            650,
                            450));

            scrollPane.setBackground(
                    AppTheme.OUTPUT_BACKGROUND);

            scrollPane.getViewport()
                    .setBackground(
                            AppTheme.OUTPUT_BACKGROUND);

            scrollPane.setOpaque(
                    true);

            scrollPane.getViewport()
                    .setOpaque(
                            true);

            JOptionPane.showMessageDialog(
                    this,
                    scrollPane,
                    "Student Records",
                    JOptionPane.INFORMATION_MESSAGE);
        }

        // DELETE STUDENT
        else if (e.getSource()
                == deleteButton) {

            try {

                int id =
                        Integer.parseInt(
                                DialogUtils.showInputDialog(
                                        this,
                                        "Enter Student ID to Delete"));

                service.deleteStudent(
                        id);

                JOptionPane.showMessageDialog(
                        this,
                        "Delete Operation Completed");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Student ID");
            }
        }
    }
}