class Student {
    String Name;
    int Age;

    void display() {
        System.out.println("Name: " + Name);
        System.out.println("Age: " + Age);
    }
}

public class b1Question {
    public static void main(String[] args) {
        Student sc = new Student();
        sc.Name = "Joy";
        sc.Age = 22;
        sc.display();
    }
}