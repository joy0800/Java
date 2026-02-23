import java.util.Scanner;
public class a2Question {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Radius of the circle: ");
        int radius = sc.nextInt();
        System.out.println("The area of the circle: " + 3.14*radius*radius);
        System.out.println("The perimeter of the circle: " + 3.14*radius*2);
        sc.close();
    }
}