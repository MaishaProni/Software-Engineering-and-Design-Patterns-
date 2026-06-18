import java.util.List;
import java.util.ArrayList;

class Student {

    private int studentId;
    private String name;
    private List<Course> courses = new ArrayList<>();

    public Student(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    // public void enroll(Course course) {
    //     courses.add(course);
    // }

    // public void showcourses() {

    //     for(Course course : courses){
    //         System.out.println(course.getCourseName());
    //     }
    // }
    
}

class Course {

    private String courseCode;
    private String courseName;
    private List<Student> enrolledstudents = new ArrayList<>();

    public Course(String courseCode, String courseName) {
        this.courseCode = courseCode;
        this.courseName = courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    // public void enrollstudent(Student student) {
    //     enrolledstudents.add(student);
    // }

    // public void showenrolledstrudents() {

    //     for(Student student: enrolledstudents){
    //         System.out.print(student.getName());
    //     }


    // }


}

// class Enrollment {

//     private Student student;
//     private Course course;

//     public Enrollment(Student student, Course course) {
//         this.student = student;
//         this.course = course;
//         student.enroll(course);
//         course.enrollstudent(student);
//     }

// }

interface EnrollmentManager{
    void enroll(Student s1, Course c1);

}

class enrollmentService implements EnrollmentManager {
    List<Enrollment> allEnrollments = new ArrayList<>();

    public void enroll( Student student, Course course){
        allEnrollments.add(new Enrollment(student, course));
    }

    public void showEnrollments() {
        for (Enrollment e : allEnrollments){
            System.out.print(e);
        }
    }

     public void showEnrollmentsbycourse(Course c) {
        for (Enrollment e : allEnrollments){
            if(e.getCourse().equals(c)){
                System.out.print(e);

            }
            
        }
    }

     public void showEnrollmentsbystudent(Student s) {
        for (Enrollment e : allEnrollments){
            if(e.getStudent().equals(s)){
                System.out.print(e.getCourse().getCourseName());

            }
            
        }
    }
}
class Enrollment {

    private Student student;
    private Course course;

    public Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
      
    }

    public Student getStudent(){
        return this.student;
    }

    public Course getCourse() {
        return this.course;
    }

}
public class Main {

    public static void main(String[] args) {

        Student student1 =
                new Student(101, "Maisha");

        Course course1 =
                new Course("CSE101", "Programming");

        enrollmentService enrollment1 =
                new enrollmentService();
        
        enrollment1.enroll(student1, course1);
        enrollment1.showEnrollmentsbystudent(student1);
    }
}