import java.io.*;
import java.net.*;
import java.util.Scanner;
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class HelloClient {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 8080);

            System.out.println("Connected to server!");

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter message for server: ");
            String clientMessage = sc.nextLine();

            out.println(clientMessage);

            String serverMessage = in.readLine();
            System.out.println("Server says: " + serverMessage);

            socket.close();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
