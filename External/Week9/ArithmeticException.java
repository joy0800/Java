import java.util.*;

public class ArithmeticException {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Enter the two number: ");
            int a = sc.nextInt();
            int b = sc.nextInt();
            if(b==0) throw new ArithmeticException("The divisor should not be zero");
            else {
                System.out.println(a+ " / " + b + " =  "+ a/b);
            }
        }
        catch(ArithmeticException e)
        {
            System.out.println("Arithmetic Exception: "+e.getMessage());
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
