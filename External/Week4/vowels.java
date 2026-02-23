import java.util.*;
import java.lang.String;

public class vowels
{

    void vowelsAndConsonants(String s1)
    {
        int vow=0,cons=0;
        for(int i=0;i<s1.length();i++)
        {
            if(s1.charAt(i)=='a' || s1.charAt(i)=='e' || s1.charAt(i)=='i' || s1.charAt(i)=='o' || s1.charAt(i)=='u' || s1.charAt(i)=='A' || s1.charAt(i)=='E' || s1.charAt(i)=='I' || s1.charAt(i)=='O' || s1.charAt(i)=='U' )
                vow++;
            else
                cons++;
        }
        System.out.println("The total number of vowels and consonants in the string "+s1+" are "+vow+"and"+cons+".");
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int size;
        System.out.println("Enter the number of Strings: ");
        size = sc.nextInt();
        String s[] = new String[size];
        vowels v = new vowels();
        int i=0,j=0;
        System.out.println("Enter %d String: "+size);
        for(i=0;i<size;i++)
        {
            s[i] = sc.next();
        }
        for(i=0;i<size;i++)
        {
            v.vowelsAndConsonants(s[i]);
        }
        sc.close();
    }
}
