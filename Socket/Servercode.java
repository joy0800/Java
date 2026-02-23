import java.net.ServerSocket;
import java.net.Socket;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class Servercode{
    public static void main(String[] args) throws Exception {
        ServerSocket ser = new ServerSocket(5000);
        System.out.println("Server Started");
        System.out.println("Waiting for client...");
        Socket s = ser.accept();
        System.out.println("Client Connected");
        BufferedReader br = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter pw = new PrintWriter(s.getOutputStream(), true);
        String msg = br.readLine();
        System.out.println("Client Says: "+msg);
        pw.println("Hello client");
    }
}
