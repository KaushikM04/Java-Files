 User Hierarchy
 
    public abstract class User {
    protected String userId;
    protected String name;
    protected String email;
    protected String password;
 
    public abstract void login();
    public abstract void logout();
}
 
 
public class Student extends User {
    private List<Enrollment> enrollments = new ArrayList<>();
    private List<Certificate> certificates = new ArrayList<>();
 
    @Override
    public void login() { /* Custom login implementation */ }
 
    @Override
    public void logout() { /* Custom logout implementation */ }
 
    public void enrollInCourse(Course course) { /* Enrollment logic */ }
    public void completeEnrollment(Enrollment enrollment) { /* Completion logic */ }
}
public class Instructor extends User {
    private List<Course> createdCourses = new ArrayList<>();
 
    @Override
    public void login() { /* Custom login implementation */ }
 
    @Override
    public void logout() { /* Custom logout implementation */ }
 
    public void createCourse(Course course) { /* Course creation logic */ }
    public void updateCourse(Course course) { /* Course update logic */ }
 
    public class Administrator extends User {
    @Override
    public void login() { /* Custom admin login */ }
 
    @Override
    public void logout() { /* Custom admin logout */ }
 
    public void manageUsers(User user) { /* Manage users logic */ }
    public void manageCourses(Course course) { /* Manage courses logic */ }
}
 public abstract class Course {
    protected String courseId;
    protected String title;
    protected String description;
    protected int duration;
    protected List<Enrollment> enrollments = new ArrayList<>();
 
    public abstract void startCourse();
 
    public void addEnrollment(Enrollment enrollment) { enrollments.add(enrollment); }
}
public class OnlineCourse extends Course {
    private String videoLink;
    private String platform;
 
    @Override
    public void startCourse() {
        System.out.println("Starting online course: " + title);
    }
}
public class OfflineCourse extends Course {
    private String location;
    private String schedule;
 
    @Override
    public void startCourse() {
        System.out.println("Starting offline course at " + location + " on " + schedule);
    }
}
public class Enrollment {
    private String enrollmentId;
    private Student student;
    private Course course;
    private String enrollmentDate;
    private String status;
    private Certificate certificate;
    private Payment payment;
 
    public void completeEnrollment() {
 
    }
}
 
public class Certificate {
    private String certificateId;
    private Student student;
    private Course course;
    private String issueDate;
    private boolean downloadable;
    private boolean verifiableOnline;
 
    public void downloadPDF() {
        // PDF download logic
    }
    public void verifyOnline() {
        // Online verification logic
    }
}
 
//4. Payment Interface and Implementations
 
 
public interface Payment {
    boolean pay(double amount);
    boolean refund(double amount);
}
 
public class CreditCardPayment implements Payment{
    private string CardNumber;
    priavte string expirydate;
 
    @Override
 
    public boolean pay (double amount){
        return true;
    }
   
    @Override
 
    public boolean refund (double){
        return true;
    }
 
}
 
 
public class UPIPayment implements Payment {
    private String upiId;
 
    @Override
    public boolean pay(double amount) {
        // UPI payment logic
        return true;
    }
    @Override
    public boolean refund(double amount) {
        // UPI refund logic
        return true;
    }
}
public class PayPalPayment implements Payment {
    private String paypalEmail;
 
    @Override
    public boolean pay(double amount) {
        // PayPal payment logic
        return true;
    }
    @Override
    public boolean refund(double amount) {
        // PayPal refund logic
        return true;
    }
}
 