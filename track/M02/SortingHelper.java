
import java.util.Comparator;

class SortingHelper implements Comparator<student1> {

    @Override

    public int compare(student1 obj1, student1 obj2) {

        return obj1.roll - obj2.roll;

        //return obj2.roll - obj1.roll ;
    }

}
