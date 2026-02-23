import java.net.Socket;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class Clientcode {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost",5000);
        System.out.println("Connected to server");
        PrintWriter pw = new PrintWriter(s.getOutputStream(), true);
        BufferedReader br = new BufferedReader(new InputStreamReader(s.getInputStream()));
        pw.println("Hello Server");
        String reply = br.readLine();
        System.out.println("Server Says: " + reply);
        System.out.println("Message sent to server");
    }
}
