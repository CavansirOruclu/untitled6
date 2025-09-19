package HomeTask;
import java.util.HashMap;
import java.util.Map;

public class StudentSystem {
    private Map<Integer, Student> students;

    public StudentSystem() {
        this.students = new HashMap<>();
    }

    public void addStudent(Student student) {
        students.put(student.getStudentId(), student);
    }

    public Student findStudentById(int studentId) {
        return students.get(studentId);
    }

    public void printAllStudents() {
        for (Student s : students.values()) {
            System.out.println("ID: " + s.getStudentId()
                    + " | Ad: " + s.getFullName()
                    + " | Ortalama: " + s.getAverageGrade());
        }
    }

    public Student getTopPerformer() {
        Student top = null;
        double maxAvg = -1;

        for (Student s : students.values()) {
            double avg = s.getAverageGrade();
            if (avg > maxAvg) {
                maxAvg = avg;
                top = s;
            }
        }
        return top;
    }
    public void printStudentsBySubject(String subject) {
        for (Student s : students.values()) {
            if (s.getGrades().containsKey(subject)) {
                System.out.println("ID: " + s.getStudentId()
                        + " | Ad: " + s.getFullName()
                        + " | " + subject + ": " + s.getGrades().get(subject));
            }
        }
    }
}

