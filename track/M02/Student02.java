
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

class Student02 {

    String name;
    int marks;

    Student02(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
}

class SortByName implements Comparator<Student02> {

    public int compare(Student02 a, Student02 b) {
        if (a.name.compareTo(b.name) > 0) {
            return 1;
        } else if (a.name.compareTo(b.name) < 0) {
            return -1;
        } else {
            return 0;
        }
    }
}

class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Student02> students = new ArrayList<Student02>();

        for (int i = 0; i < 3; i++) {
            students.add(new Student02(sc.next(), sc.nextInt()));
        }

        Collections.sort(students, new SortByName());

        for (Student02 s : students) {
            System.out.println(s.name + " " + s.marks);
        }
    }
}
