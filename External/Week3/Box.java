import java.util.*;
class Box
{
    Box(double a,double b,double c)
    {
        System.out.println("The volume of the box is " + a*b*c);
    }
    double volume(double l,double w,double h)
    {
        return l*w*h;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("The length of the box is: ");
        double l = sc.nextDouble();
        System.out.println("The width of the box is: ");
        double w = sc.nextDouble();
        System.out.println("The height of the box is: ");
        double h = sc.nextDouble();
        Box b1 = new Box(l,w,h);

        System.out.println("Using a methods: ");
        System.out.println("The volume of the box is " + b1.volume(l,w,h));
        sc.close();
    }
}