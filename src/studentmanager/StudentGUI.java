package studentmanager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentGUI extends JFrame {

    JTextField nameField;
    JTextField emailField;
    JTextField courseField;

    JButton addButton;
    JButton viewButton;

    JTextArea outputArea;

    StudentDAO dao = new StudentDAO();

    public StudentGUI() {

        setTitle("Student Management System");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        JLabel title = new JLabel("STUDENT MANAGEMENT SYSTEM");
        title.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel nameLabel = new JLabel("Name:");
        JLabel emailLabel = new JLabel("Email:");
        JLabel courseLabel = new JLabel("Course:");

        nameField = new JTextField(20);
        emailField = new JTextField(20);
        courseField = new JTextField(20);

        addButton = new JButton("Add Student");
        viewButton = new JButton("View Students");

        outputArea = new JTextArea(15, 40);
        outputArea.setEditable(false);

        JScrollPane scrollPane =
                new JScrollPane(outputArea);

        add(title);

        add(nameLabel);
        add(nameField);

        add(emailLabel);
        add(emailField);

        add(courseLabel);
        add(courseField);

        add(addButton);
        add(viewButton);

        add(scrollPane);

        // ADD STUDENT BUTTON
        addButton.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                String name = nameField.getText();
                String email = emailField.getText();
                String course = courseField.getText();

                Student student =
                        new Student(name, email, course);

                boolean success =
                        dao.addStudent(student);

                if(success) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Student Added Successfully!"
                    );

                    nameField.setText("");
                    emailField.setText("");
                    courseField.setText("");

                } else {

                    JOptionPane.showMessageDialog(
                            null,
                            "Failed to Add Student"
                    );
                }
            }
        });

        // VIEW STUDENTS BUTTON
        viewButton.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                outputArea.setText("");

                dao.viewStudents(outputArea);
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {

        new StudentGUI();
    }
}