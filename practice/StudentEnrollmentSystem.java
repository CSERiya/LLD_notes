package practice;

import java.util.List;
import java.util.ArrayList;

class Student {
    private String id;
    private String name;

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public void updateName(String name) {
        if (name != null)
            this.name = name;
    }
}

class Course {
    private String courseId;
    private String title;
    private List<Student> students;

    public Course(String id, String title) {
        this.courseId = id;
        this.title = title;
        this.students = new ArrayList<>();
    }

    public void addStudents(Student student) {
        if (student == null)
            return;

        if (!students.contains(student))
            students.add(student);
    }

    public void removeStudent(Student student) {
        if (student == null)
            return;
        students.remove(student);
    }

    public int getStudentCount() {
        return students.size();
    }

    public String getCourseId() {
        return this.courseId;
    }
}

class CourseService {
    public void enrollCourse(Student student, Course course) {
        if (!validateEnrollment(student, course))
            return;

        course.addStudents(student);
        recordEnrollment(student, course);
    }

    public boolean validateEnrollment(Student student, Course course) {
        return student != null && course != null;
    }

    public void recordEnrollment(Student student, Course course) {
        System.out.println("Student " + student.getId() + " enrolled in Course " + course.getCourseId());
    }
}

public class StudentEnrollmentSystem {
    public static void main(String[] args) {
        Student s1 = new Student("S1", "Riya Kumari");
        Student s2 = new Student("S2", "Rishabh");

        Course c1 = new Course("C1", "BTech");

        CourseService service = new CourseService();

        service.enrollCourse(s1, c1);
        service.enrollCourse(s2, c1);
    }
}
