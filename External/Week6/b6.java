import java.util.*;
public class b6
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        byte by;
        boolean bo;
        System.out.println("Enter an integer: ");
        num = sc.nextInt();
        System.out.println("Enter a byte number: ");
        by = sc.nextByte();
        System.out.println("Enter a boolean value: ");
        bo = sc.nextBoolean();

        Integer i = num;
        Byte b = by;
        Boolean bol = bo;

        Vector<Object> v = new Vector<>();
        v.addElement(i);
        v.addElement(b);
        v.addElement(bol);
        System.out.print(v);
    }
}
