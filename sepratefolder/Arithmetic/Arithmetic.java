import java.io.*;
import java.net.*;
import java.util.Scanner;
import java.io.*;
import java.net.*;

public class Arithmetic {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 8080);

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);

            Scanner sc = new Scanner(System.in);

            while (true) {
                System.out.print("Enter expression: ");
                String expression = sc.nextLine();

                if (expression.equalsIgnoreCase("exit")) {
                    out.println("exit");
                    break;
                }

                if (!expression.matches("\\d+(\\.\\d+)?[+\\-*/]\\d+(\\.\\d+)?")) {
                    System.out.println("Invalid expression. Use format like 10+20");
                    continue;
                }

                out.println(expression);

                String result = in.readLine();

                System.out.println("Result: " + result);
            }

            socket.close();
            sc.close();

        } catch (ConnectException e) {
            System.out.println("Could not connect to server.");
        } catch (IOException e) {
            System.out.println("Client Error: " + e.getMessage());
        }
    }
}
