import java.util.*;
import java.lang.Math;

class calculator
{
    static int powerInt(int num1,int num2)
    {
        int pro = 1;
        for(int i=1;i<=num2;i++)
        {
            pro = pro * num1;
        }
        return pro;
    }

    static double powerDouble(double num1,double num2)
    {
        return Math.pow(num1,num2);
    }

    calculator()
    {
        count++;
    }

    static int count = 0;
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("power(int,int): "+ powerInt(3,4));
        System.out.println("power(double,double): "+ powerDouble(3.5,4.5));
        calculator c1 = new calculator();
        calculator c2 = new calculator();
        System.out.println("The total number of objects in the program  are: " + count);
        sc.close();
    }

}