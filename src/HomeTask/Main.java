package HomeTask;

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student(1, "Cavanshir Oruclu");
        Student s2 = new Student(2, "Aysel Hüseynova");
        Student s3 = new Student(3, "Firaqe Qasımova");

        s1.addGrade("Riyaziyyat", 90);
        s1.addGrade("Fizika", 85);
        s2.addGrade("Riyaziyyat", 100);
        s2.addGrade("Kimya", 95);
        s3.addGrade("Fizika", 70);
        s3.addGrade("Kimya", 75);

        StudentSystem system = new StudentSystem();

        system.addStudent(s1);
        system.addStudent(s2);
        system.addStudent(s3);

        System.out.println("----- Bütün tələbələr -----");
        system.printAllStudents();
        Student found = system.findStudentById(2);
        if (found != null) {
            System.out.println("Tapıldı: " + found.getFullName() + "  Orta bal: " + found.getAverageGrade());
        } else {
            System.out.println("Bu ID-yə sahib tələbə yoxdur.");
        }

        Student notFound = system.findStudentById(99);
        if (notFound != null) {
            System.out.println("Tapıldı: " + notFound.getFullName());
        } else {
            System.out.println("Bu ID-yə sahib tələbə yoxdur.");
        }

        System.out.println("----- Ən yaxşı tələbə -----");
        Student top = system.getTopPerformer();
        if (top != null) {
            System.out.println("Ən yüksək ortalama: " + top.getFullName() + "  Orta bal: " + top.getAverageGrade());
        }

        System.out.println("---- Riyaziyyat fənninə görə tələbələr -----");
        system.printStudentsBySubject("Riyaziyyat");
    }
}

