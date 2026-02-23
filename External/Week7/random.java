import java.util.*;
public class random {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the boundaries: ");
        int lower = sc.nextInt();
        int upper = sc.nextInt();
        if(lower>=upper)
        {
            System.out.println("The lower bound should be less than the of the upper bound");
        }
        else if(lower<0)
        {
            System.out.println("The lower bound should be greater thab or equal to zero");
        }
        else
        {
            Random r = new Random();
            System.out.println("Enter the number of random numbers you would like to generate: ");
            int num = sc.nextInt();
            System.out.println("Random number: ");
            for(int i=0;i<num;i++)
            {
                int Random = r.nextInt(upper-lower+1)+lower;
                System.out.println(Random+"");
            }
        }
    }
}
