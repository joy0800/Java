import java.util.*;

import Java.External.Week6.Week6a.Student;
import Java.External.Week6.Week6b.sport;
import sport.*;
import Student.*;

class report extends Student implements sport {
    public void details()
    {
        System.out.println("Sport increare the capability");
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        report r = new report();
        System.out.println("Enter your Name: ");
        r.name = sc.nextLine();
        System.out.println("Enter the roll number: ");
        r.roll = sc.nextInt();
        r.display();
        r.details();
        sc.close();
    }
}