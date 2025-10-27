import java.util.*;

// 🔹 Main Application (Menu-driven)
public class StudentManagementSystem {
    private static List<Student> students = new ArrayList<>();
    private static List<Teacher> teachers = new ArrayList<>();
    private static List<Course> courses = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Teacher");
            System.out.println("3. Add Course");
            System.out.println("4. Enroll Student in Course");
            System.out.println("5. Assign Course to Teacher");
            System.out.println("6. Add Marks for Student");
            System.out.println("7. Show All Students");
            System.out.println("8. Show All Teachers");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> addTeacher();
                case 3 -> addCourse();
                case 4 -> enrollStudent();
                case 5 -> assignCourse();
                case 6 -> addMarks();
                case 7 -> showAllStudents();
                case 8 -> showAllTeachers();
                case 9 -> running = false;
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void addStudent() {
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Person ID: ");
        String pid = sc.nextLine();
        System.out.print("Enter Student ID: ");
        String sid = sc.nextLine();

        students.add(new Student(name, pid, sid));
        System.out.println("✅ Student added successfully!");
    }

    private static void addTeacher() {
        System.out.print("Enter Teacher Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Person ID: ");
        String pid = sc.nextLine();
        System.out.print("Enter Teacher ID: ");
        String tid = sc.nextLine();

        teachers.add(new Teacher(name, pid, tid));
        System.out.println("✅ Teacher added successfully!");
    }

    private static void addCourse() {
        System.out.print("Enter Course ID: ");
        String cid = sc.nextLine();
        System.out.print("Enter Course Name: ");
        String cname = sc.nextLine();

        courses.add(new Course(cid, cname));
        System.out.println("✅ Course added successfully!");
    }

    private static void enrollStudent() {
        if (students.isEmpty() || courses.isEmpty()) {
            System.out.println("⚠️ Add students and courses first!");
            return;
        }

        System.out.println("Select Student:");
        for (int i = 0; i < students.size(); i++) {
            System.out.println((i+1) + ". " + students.get(i).getName());
        }
        int sIndex = sc.nextInt() - 1;

        System.out.println("Select Course:");
        for (int i = 0; i < courses.size(); i++) {
            System.out.println((i+1) + ". " + courses.get(i));
        }
        int cIndex = sc.nextInt() - 1;
        sc.nextLine();

        students.get(sIndex).enrollCourse(courses.get(cIndex));
        System.out.println("✅ Student enrolled in course!");
    }

    private static void assignCourse() {
        if (teachers.isEmpty() || courses.isEmpty()) {
            System.out.println("⚠️ Add teachers and courses first!");
            return;
        }

        System.out.println("Select Teacher:");
        for (int i = 0; i < teachers.size(); i++) {
            System.out.println((i+1) + ". " + teachers.get(i).getName());
        }
        int tIndex = sc.nextInt() - 1;

        System.out.println("Select Course:");
        for (int i = 0; i < courses.size(); i++) {
            System.out.println((i+1) + ". " + courses.get(i));
        }
        int cIndex = sc.nextInt() - 1;
        sc.nextLine();

        teachers.get(tIndex).assignCourse(courses.get(cIndex));
        System.out.println("✅ Course assigned to teacher!");
    }

    private static void addMarks() {
        if (students.isEmpty()) {
            System.out.println("⚠️ No students available!");
            return;
        }

        System.out.println("Select Student:");
        for (int i = 0; i < students.size(); i++) {
            System.out.println((i+1) + ". " + students.get(i).getName());
        }
        int sIndex = sc.nextInt() - 1;

        Student stu = students.get(sIndex);
        System.out.println("Select Course to Add Marks:");
        for (int i = 0; i < courses.size(); i++) {
            System.out.println((i+1) + ". " + courses.get(i));
        }
        int cIndex = sc.nextInt() - 1;

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();
        sc.nextLine();

        stu.addMarks(courses.get(cIndex), marks);
        System.out.println("✅ Marks added!");
    }

    private static void showAllStudents() {
        for (Student s : students) {
            s.showDetails();
        }
    }

    private static void showAllTeachers() {
        for (Teacher t : teachers) {
            t.showDetails();
        }
    }
}

// 🔹 Abstraction: Base class Person
abstract class Person {
    private String name;
    private String id;

    public Person(String name, String id) {
        this.name = name;
        this.id = id;
    }
    public String getName() { return name; }
    public String getId() { return id; }

    public abstract void showDetails(); // Abstract method
}

// 🔹 Course class
class Course {
    private String courseId;
    private String courseName;

    public Course(String courseId, String courseName) {
        this.courseId = courseId;
        this.courseName = courseName;
    }

    public String getCourseId() { return courseId; }
    public String getCourseName() { return courseName; }

    @Override
    public String toString() {
        return courseId + " - " + courseName;
    }
}

// 🔹 Interface for Polymorphism
interface Evaluatable {
    String calculateGrade(int marks);
}

// 🔹 Student class: Inheritance + Encapsulation
class Student extends Person implements Evaluatable {
    private String studentId;
    private List<Course> courses = new ArrayList<>();
    private Map<Course, Integer> marks = new HashMap<>();

    public Student(String name, String id, String studentId) {
        super(name, id);
        this.studentId = studentId;
    }

    public String getStudentId() { return studentId; }

    public void enrollCourse(Course course) {
        courses.add(course);
    }

    public void addMarks(Course course, int mark) {
        marks.put(course, mark);
    }

    @Override
    public String calculateGrade(int marks) {
        if (marks >= 90) return "A";
        else if (marks >= 75) return "B";
        else if (marks >= 50) return "C";
        else return "F";
    }

    @Override
    public void showDetails() {
        System.out.println("\nStudent: " + getName() + " (" + studentId + ")");
        for (Course c : courses) {
            int score = marks.getOrDefault(c, 0);
            System.out.println("  " + c + " -> " + score + " (" + calculateGrade(score) + ")");
        }
    }
}

// 🔹 Teacher class
class Teacher extends Person {
    private String teacherId;
    private List<Course> teachingCourses = new ArrayList<>();

    public Teacher(String name, String id, String teacherId) {
        super(name, id);
        this.teacherId = teacherId;
    }

    public void assignCourse(Course course) {
        teachingCourses.add(course);
    }

    @Override
    public void showDetails() {
        System.out.println("\nTeacher: " + getName() + " (" + teacherId + ")");
        System.out.println("Teaches: " + teachingCourses);
    }
}
