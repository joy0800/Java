import java.io.*;
public class copyfile {
    public static void main(String[] args) {
        try {
            FileReader fr = new FileReader("input.txt");
            FileWriter fw = new FileWriter("output.txt");
            int c;
            while((c=fr.read()) != -1)
            {
                fw.write(c);
            }
            fr.close();
            fw.close();
            System.out.println("File is copied Successfully");
        } catch (Exception e)
        {
            System.out.println(e);
        }
    }
}
