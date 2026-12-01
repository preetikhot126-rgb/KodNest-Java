
class student1 implements Comparable<student1> {

    int roll;

    String name;

    double marks;

    student1(int roll, String name, double marks) {

        this.roll = roll;

        this.name = name;

        this.marks = marks;

    }

    @Override

    public int compareTo(student1 obj) {

        if (this.roll > obj.roll) {

            return 1;

        } else if (this.roll < obj.roll) {

            return -1;

        } else {

            return 0;

        }

    }

//	 @Override
//	 public int compareTo(Student obj)
//	 {
//		return this.roll - obj.roll;
//		//return  obj.roll-this.roll;
//	 }
    @Override

    public String toString() {

        return roll + " " + name + " " + marks;

    }

}
