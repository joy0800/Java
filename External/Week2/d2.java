import java.util.Scanner;

class d2
{
    public static void main(String[] args)
    {
        int i=0,j=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of years: ");
        int years = sc.nextInt();
        System.out.println("Enter the number of ids: ");
        int ids = sc.nextInt();
        int[][] arr= new int[years][ids];
        System.out.println("Enter the total number of saled items: ");
        for(i=0;i<years;i++)
        {
            for(j=0;j<ids;j++)
            {
                arr[i][j] = sc.nextInt();
            }
        }
        int max = arr[0][0];
        int max_year = 0;
        int max_item = 0;
        for(i=0;i<years;i++)
        {
            for(j=0;j<ids;j++)
            {
                if(max<arr[i][j])
                {
                    max = arr[i][j];
                    max_year = i;
                    max_item = j;
                }
            }
        }
        System.out.println("The maximum sales in the years " + (max_year+1) + " on the id number " + (max_item+1));
        sc.close();
    }
}