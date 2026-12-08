import java.io.*;
import java.net.*;
import java.util.Scanner;
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class HelloServer {
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(8080);

            System.out.println("Server is waiting for connection...");

            Socket socket = serverSocket.accept();

            System.out.println("Client connected!");

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);

            Scanner sc = new Scanner(System.in);

            String clientMessage = in.readLine();
            System.out.println("Client says: " + clientMessage);

            System.out.print("Enter message for client: ");
            String serverMessage = sc.nextLine();

            out.println(serverMessage);

            socket.close();
            serverSocket.close();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
