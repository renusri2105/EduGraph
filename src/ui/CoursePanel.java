package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import models.Course;
import services.CourseService;
import datastructures.Graph;
import utils.AppTheme;
import utils.DialogUtils;

public class CoursePanel extends JFrame
        implements ActionListener {

    JButton addButton;
    JButton viewButton;
    JButton deleteButton;
    JButton graphButton;

    CourseService service =
            new CourseService();

    Graph graph =
            new Graph();

    public CoursePanel() {

        setTitle("Course Panel");

        setSize(600, 500);

        setLayout(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE);

        // Theme
        getContentPane().setBackground(
                AppTheme.COURSE_BACKGROUND);

        // Title
        JLabel title =
                new JLabel(
                "Course Management");

        title.setBounds(
                140,
                30,
                350,
                40);

        title.setFont(
                AppTheme.TITLE_FONT);

        title.setForeground(
                AppTheme.TEXT);

        add(title);

        // Add Course Button
        addButton =
                new JButton(
                "Add Course");

        addButton.setBounds(
                180,
                100,
                220,
                40);

        addButton.setBackground(
                AppTheme.BUTTON);

        addButton.setForeground(
                Color.WHITE);

        addButton.setFont(
                AppTheme.BUTTON_FONT);

        addButton.addActionListener(this);

        add(addButton);

        // View Course Button
        viewButton =
                new JButton(
                "View Courses");

        viewButton.setBounds(
                180,
                170,
                220,
                40);

        viewButton.setBackground(
                AppTheme.BUTTON);

        viewButton.setForeground(
                Color.WHITE);

        viewButton.setFont(
                AppTheme.BUTTON_FONT);

        viewButton.addActionListener(this);

        add(viewButton);

        // Delete Course Button
        deleteButton =
                new JButton(
                "Delete Course");

        deleteButton.setBounds(
                180,
                240,
                220,
                40);

        deleteButton.setBackground(
                AppTheme.BUTTON);

        deleteButton.setForeground(
                Color.WHITE);

        deleteButton.setFont(
                AppTheme.BUTTON_FONT);

        deleteButton.addActionListener(this);

        add(deleteButton);

        // Graph Button
        graphButton =
                new JButton(
                "View Prerequisite Graph");

        graphButton.setBounds(
                180,
                310,
                220,
                40);

        graphButton.setBackground(
                AppTheme.BUTTON);

        graphButton.setForeground(
                Color.WHITE);

        graphButton.setFont(
                AppTheme.BUTTON_FONT);

        graphButton.addActionListener(this);

        add(graphButton);

        // Load Existing Graph Data
        for(Course c :
                service.getCourses()) {

            graph.addCourse(
                    c.getCourseName());

            if(!c.getPrerequisite()
                    .equalsIgnoreCase(
                            "None")) {

                graph.addPrerequisite(
                        c.getPrerequisite(),
                        c.getCourseName());
            }
        }

        setLocationRelativeTo(null);

        setVisible(true);
    }

    @Override
    public void actionPerformed(
            ActionEvent e) {

        // ADD COURSE
        if(e.getSource()
                == addButton) {

            try {

                int id =
                        Integer.parseInt(

                        DialogUtils
                        .showInputDialog(
                        this,
                        "Enter Course ID"));

                String name =
                        DialogUtils
                        .showInputDialog(
                        this,
                        "Enter Course Name");

                String FacultyName =
                        DialogUtils
                        .showInputDialog(
                        this,
                        "Enter FacultyName");

                int duration =
                        Integer.parseInt(

                        DialogUtils
                        .showInputDialog(
                        this,
                        "Enter Duration"));

                int difficulty =
                        Integer.parseInt(

                        DialogUtils
                        .showInputDialog(
                        this,
                        "Enter Difficulty Level"));

                String module =
                        DialogUtils
                        .showInputDialog(
                        this,
                        "Enter Module");

                String prerequisite =
                        DialogUtils
                        .showInputDialog(
                        this,
                        "Enter Prerequisite");

                Course course =
                        new Course(
                                id,
                                name,
                                FacultyName,
                                duration,
                                difficulty,
                                module,
                                prerequisite);

                boolean added =
                        service.addCourse(
                                course);

                if(added) {

                    graph.addCourse(
                            name);

                    if(!prerequisite.isEmpty()
                            &&
                            !prerequisite.equalsIgnoreCase(
                                    "None")) {

                        graph.addPrerequisite(
                                prerequisite,
                                name);
                    }

                    JOptionPane.showMessageDialog(
                            this,
                            "Course Added Successfully");

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Course ID or Faculty Name Already Exists",
                            "Duplicate Entry",
                            JOptionPane.ERROR_MESSAGE);
                }

            } catch(Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Input");
            }
        }

     // VIEW COURSES
        else if(e.getSource()
                == viewButton) {

            StringBuilder data =
                    new StringBuilder();

            if(service.getCourses()
                    .isEmpty()) {

                data.append(
                "No Courses Available");

            } else {

                for(Course c :
                        service.getCourses()) {

                    data.append(
                    "====================\n");

                    data.append(
                    "Course Details\n");

                    data.append(
                    "====================\n");

                    data.append(
                            c.toString());

                    data.append(
                    "\n\n");
                }
            }

            JTextArea textArea =
                    new JTextArea(data.toString());

            textArea.setEditable(false);

            textArea.setLineWrap(true);

            textArea.setWrapStyleWord(true);

            textArea.setFont(
                    AppTheme.BUTTON_FONT);

            // OUTPUT THEME
            textArea.setBackground(
                    AppTheme.OUTPUT_BACKGROUND);

            textArea.setForeground(
                    AppTheme.TEXT);

            textArea.setCaretColor(
                    AppTheme.TEXT);

            JScrollPane scrollPane =
                    new JScrollPane(textArea);

            scrollPane.setPreferredSize(
                    new Dimension(600, 400));

            // IMPORTANT FIX
            scrollPane.setBackground(
                    AppTheme.OUTPUT_BACKGROUND);

            scrollPane.getViewport()
                    .setBackground(
                            AppTheme.OUTPUT_BACKGROUND);

            scrollPane.setOpaque(true);

            scrollPane.getViewport()
                    .setOpaque(true);

            JOptionPane.showMessageDialog(
                    this,
                    scrollPane,
                    "Course Details",
                    JOptionPane.INFORMATION_MESSAGE);
        }
        
        // DELETE COURSE
        else if(e.getSource()
                == deleteButton) {

            try {

                int id =
                        Integer.parseInt(

                        DialogUtils
                        .showInputDialog(
                        this,
                        "Enter Course ID"));

                service.deleteCourse(
                        id);

                JOptionPane.showMessageDialog(
                        this,
                        "Course Deleted Successfully");

            } catch(Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Course ID");
            }
        }

     // VIEW GRAPH
        else if(e.getSource()
                == graphButton) {

            StringBuilder data =
                    new StringBuilder();

            data.append(
            "===== PREREQUISITE GRAPH =====\n\n");

            for(Course c :
                    service.getCourses()) {

                if(!c.getPrerequisite()
                        .equalsIgnoreCase(
                                "None")) {

                    data.append(
                            c.getPrerequisite())

                            .append(
                            "  →  ")

                            .append(
                            c.getCourseName())

                            .append("\n");
                }
            }

            JTextArea textArea =
                    new JTextArea(
                            data.toString());

            textArea.setEditable(false);

            textArea.setBackground(
                    AppTheme.OUTPUT_BACKGROUND);

            textArea.setForeground(
                    AppTheme.TEXT);

            textArea.setFont(
                    AppTheme.BUTTON_FONT);

            JScrollPane scrollPane =
                    new JScrollPane(
                            textArea);

            scrollPane.setPreferredSize(
                    new Dimension(
                            500,
                            300));

            scrollPane.setBackground(
                    AppTheme.OUTPUT_BACKGROUND);

            scrollPane.getViewport()
                    .setBackground(
                            AppTheme.OUTPUT_BACKGROUND);

            JOptionPane.showMessageDialog(
                    this,
                    scrollPane,
                    "Prerequisite Graph",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }
}