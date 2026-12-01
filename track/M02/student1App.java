
import java.util.*;

public class student1App {

    public static void main(String[] args) {

        student1 s1 = new student1(11, "Amith", 80.5);

        student1 s2 = new student1(13, "Rohit", 70.5);

        student1 s3 = new student1(12, "Mohit", 60.5);

        ArrayList al = new ArrayList();

        al.add(s1);

        al.add(s2);

        al.add(s3);

        System.out.println(al);

        Collections.sort(al);

        System.out.println(al);

    }

}
