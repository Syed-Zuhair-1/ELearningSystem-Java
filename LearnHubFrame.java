package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import model.*;
import service.*;

/** Swing presentation layer. Business operations are delegated to LearnHubService. */
public class LearnHubFrame extends JFrame {
    private LearnHubService service;
    private JTextField nameField = new JTextField(18), emailField = new JTextField(18);
    private JComboBox<String> levelBox = new JComboBox<String>(new String[]{"Beginner","Intermediate","Advanced"});
    private JTextField studentIdField = new JTextField(7), courseIdField = new JTextField(7), paymentDetail = new JTextField(16);
    private JComboBox<String> paymentBox = new JComboBox<String>(new String[]{"Card","Mobile Wallet","Bank Transfer"});
    private JTextField learnStudent = new JTextField(7), learnCourse = new JTextField(7), lessonNo = new JTextField(5);
    private JTextArea output = new JTextArea(12, 55);

    public LearnHubFrame(LearnHubService service) {
        super("LearnHub | E-Learning System");
        this.service = service;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 620);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        JLabel heading = new JLabel("  LEARNHUB  |  E-LEARNING MANAGEMENT", JLabel.LEFT);
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setBorder(BorderFactory.createEmptyBorder(18,12,18,12));
        add(heading, BorderLayout.NORTH);
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Dashboard", dashboard());
        tabs.addTab("Register Student", registration());
        tabs.addTab("Courses & Enrollment", enrollment());
        tabs.addTab("Learning & Progress", learning());
        add(tabs, BorderLayout.CENTER);
        output.setEditable(false);
        output.setLineWrap(true);
        output.setWrapStyleWord(true);
        add(new JScrollPane(output), BorderLayout.SOUTH);
        refreshCourses();
    }
    private JPanel dashboard() {
        JPanel p = new JPanel(new BorderLayout(10,10));
        JLabel welcome = new JLabel("<html><center><h1>Welcome to LearnHub</h1>"
            + "<p>Learn new skills, enroll in courses and track your progress.</p></center></html>", JLabel.CENTER);
        p.add(welcome, BorderLayout.CENTER);
        JButton courses = new JButton("Show Available Courses");
        courses.addActionListener(e -> refreshCourses());
        p.add(courses, BorderLayout.SOUTH);
        return p;
    }
    private JPanel registration() {
        JPanel p = new JPanel(new GridLayout(5,2,10,10));
        p.setBorder(BorderFactory.createEmptyBorder(35,80,100,80));
        p.add(new JLabel("Full Name:")); p.add(nameField);
        p.add(new JLabel("Email Address:")); p.add(emailField);
        p.add(new JLabel("Learning Level:")); p.add(levelBox);
        JButton register = new JButton("Register Student");
        register.addActionListener(e -> {
            try {
                Student s = service.registerStudent(nameField.getText(), emailField.getText(), (String)levelBox.getSelectedItem());
                showMessage("Registration successful. Student ID: " + s.getUserId());
                nameField.setText(""); emailField.setText("");
            } catch (IllegalArgumentException ex) { error(ex.getMessage()); }
        });
        p.add(new JLabel("")); p.add(register);
        return p;
    }
    private JPanel enrollment() {
        JPanel p = new JPanel(new BorderLayout(8,8));
        JPanel form = new JPanel(new GridLayout(5,2,8,8));
        form.setBorder(BorderFactory.createEmptyBorder(18,25,18,25));
        form.add(new JLabel("Student ID:")); form.add(studentIdField);
        form.add(new JLabel("Course ID:")); form.add(courseIdField);
        form.add(new JLabel("Payment Method:")); form.add(paymentBox);
        form.add(new JLabel("Payment detail (16-digit card / 03 mobile / account ref):")); form.add(paymentDetail);
        JButton enroll = new JButton("Enroll & Pay");
        enroll.addActionListener(e -> {
            try {
                Enrollment en = service.enroll(readInt(studentIdField), readInt(courseIdField),
                    (String)paymentBox.getSelectedItem(), paymentDetail.getText().trim());
                showMessage("Enrollment successful! Enrollment ID: " + en.getEnrollmentId()
                    + "\nPaid: Rs. " + en.getAmountPaid());
                refreshCourses();
            } catch (IllegalArgumentException ex) { error(ex.getMessage()); }
        });
        form.add(new JLabel("")); form.add(enroll);
        p.add(form,BorderLayout.NORTH);
        JButton refresh = new JButton("Refresh Course List");
        refresh.addActionListener(e -> refreshCourses());
        p.add(refresh,BorderLayout.SOUTH);
        return p;
    }
    private JPanel learning() {
        JPanel p = new JPanel(new GridLayout(5,2,10,10));
        p.setBorder(BorderFactory.createEmptyBorder(25,45,55,45));
        p.add(new JLabel("Student ID:")); p.add(learnStudent);
        p.add(new JLabel("Course ID:")); p.add(learnCourse);
        p.add(new JLabel("Lesson Number:")); p.add(lessonNo);
        JButton complete = new JButton("Complete Lesson");
        complete.addActionListener(e -> {
            try {
                service.completeLesson(readInt(learnStudent),readInt(learnCourse),readInt(lessonNo));
                Enrollment en = service.findEnrollment(readInt(learnStudent),readInt(learnCourse));
                showMessage("Lesson completed. Current progress: " + en.getProgressPercent() + "%");
            } catch (IllegalArgumentException ex) { error(ex.getMessage()); }
        });
        JButton progress = new JButton("View Progress");
        progress.addActionListener(e -> {
            try {
                Enrollment en = service.findEnrollment(readInt(learnStudent),readInt(learnCourse));
                if (en == null) throw new IllegalArgumentException("No enrollment found.");
                showMessage(en.getCourse().getTitle() + "\nProgress: " + en.getProgressPercent()
                    + "% (" + en.countLessonsDone() + "/" + en.getCourse().getLessonCount() + " lessons)");
            } catch (IllegalArgumentException ex) { error(ex.getMessage()); }
        });
        JButton certificate = new JButton("Get Certificate");
        certificate.addActionListener(e -> {
            try {
                Certificate c = service.issueCertificate(readInt(learnStudent),readInt(learnCourse));
                showMessage("Certificate issued: " + c.getCertificateId() + " | " + c.getCourseTitle());
            } catch (IllegalArgumentException ex) { error(ex.getMessage()); }
        });
        p.add(complete); p.add(progress); p.add(certificate); p.add(new JLabel(""));
        return p;
    }
    private int readInt(JTextField field) {
        try { return Integer.parseInt(field.getText().trim()); }
        catch (NumberFormatException ex) { throw new IllegalArgumentException("IDs and lesson number must be whole numbers."); }
    }
    private void refreshCourses() {
        StringBuilder b = new StringBuilder("AVAILABLE COURSES\n");
        Course[] courses = service.getCourses();
        for (int i=0;i<service.getCourseCount();i++) {
            Course c=courses[i];
            b.append("ID ").append(c.getCourseId()).append(" | ").append(c.getTitle())
             .append(" | Instructor: ").append(c.getInstructor().getName())
             .append(" | Rs. ").append(c.getPrice()).append(" | Seats: ").append(c.getSeatsLeft()).append("\n");
        }
        output.setText(b.toString());
    }
    private void showMessage(String message) {
        output.setText(message);
        JOptionPane.showMessageDialog(this,message,"LearnHub",JOptionPane.INFORMATION_MESSAGE);
    }
    private void error(String message) {
        JOptionPane.showMessageDialog(this,message,"Input / Operation Error",JOptionPane.ERROR_MESSAGE);
    }
}
