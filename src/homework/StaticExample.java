package homework;

public class StaticExample{

        static int totalStudents = 0; // общая переменная для всей школы
        String studentName;           // имя конкретного ученика

        public StaticExample(String studentName) {
            this.studentName = studentName;
            totalStudents++; // увеличиваем общее количество учеников
        }

        public static void main(String[] args) {
            StaticExample s1 = new StaticExample("Alice");
            StaticExample s2 = new StaticExample("Bob");
            StaticExample s3 = new StaticExample("Charlie");

            System.out.println("Total students in the school: " + totalStudents);
            System.out.println("Student 1: " + s1.studentName);
            System.out.println("Student 2: " + s2.studentName);
            System.out.println("Student 3: " + s3.studentName);
        }
    }

