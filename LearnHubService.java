package service;

import model.*;

/** Application service: coordinates use cases while Swing only handles presentation. */
public class LearnHubService {
    private ELearningSystem system;
    private PaymentFactory paymentFactory;

    // DIP: the service receives an abstraction through its constructor.
    public LearnHubService(ELearningSystem system, PaymentFactory paymentFactory) {
        this.system = system;
        this.paymentFactory = paymentFactory;
    }
    public Student registerStudent(String name, String email, String level) {
        if (name == null || name.trim().length() < 3 || email == null || !email.contains("@"))
            throw new IllegalArgumentException("Enter a name (at least 3 characters) and a valid email.");
        return system.registerStudent(name.trim(), email.trim(), level);
    }
    public Course[] getCourses() { return system.getCourses(); }
    public int getCourseCount() { return system.getCourseCount(); }
    public Student findStudent(int id) { return system.findStudent(id); }
    public Course findCourse(int id) { return system.findCourse(id); }
    public Enrollment findEnrollment(int studentId, int courseId) {
        return system.findEnrollment(studentId, courseId);
    }
    public Enrollment enroll(int studentId, int courseId, String method, String detail) {
        Student student = system.findStudent(studentId);
        Course course = system.findCourse(courseId);
        if (student == null) throw new IllegalArgumentException("Student ID was not found.");
        if (course == null) throw new IllegalArgumentException("Course ID was not found.");
        Payable payment = paymentFactory.createPayment(method, student.getName(), detail);
        if (payment == null) throw new IllegalArgumentException("Select a valid payment method.");
        Enrollment result = system.enrollStudent(student, course, payment);
        if (result == null) throw new IllegalArgumentException("Enrollment failed. Check payment details or course seats.");
        return result;
    }
    public boolean completeLesson(int studentId, int courseId, int lessonNumber) {
        Enrollment e = findEnrollment(studentId, courseId);
        if (e == null) throw new IllegalArgumentException("No enrollment found for these IDs.");
        if (!e.completeLesson(lessonNumber - 1))
            throw new IllegalArgumentException("Invalid lesson number or lesson already completed.");
        return true;
    }
    public Certificate issueCertificate(int studentId, int courseId) {
        Enrollment e = findEnrollment(studentId, courseId);
        if (e == null) throw new IllegalArgumentException("No enrollment found for these IDs.");
        Certificate c = system.issueCertificate(e);
        if (c == null) throw new IllegalArgumentException("Certificate requirements are not complete yet.");
        return c;
    }
    public ELearningSystem getSystem() { return system; }
}
