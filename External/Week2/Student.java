import java.util.*;

class Student {
    
    Student() {
        System.out.println("This is a default Constructor");
    }

    Student(int x) {
        System.out.println("The value of x is: " + x);
    }

    public static void main(String[] args) {
        Student sc1 = new Student();
        Student sc2 = new Student(10);
    }
}
