import java.net.*;
import java.io.*;
import java.util.Scanner;
import java.net.*;
import java.io.*;

public class UDPSender {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter receiver IP address: ");
        String ip = sc.nextLine();

        System.out.print("Enter file path: ");
        String path = sc.nextLine();

        File file = new File(path);

        if (!file.exists() || !file.isFile()) {
            System.out.println("File not found!");
            return;
        }

        String name = file.getName().toLowerCase();

        if (!(name.endsWith(".py") ||
              name.endsWith(".java") ||
              name.endsWith(".js") ||
              name.endsWith(".txt") ||
              name.endsWith(".mp3") ||
              name.endsWith(".wav") ||
              name.endsWith(".m4a") ||
              name.endsWith(".mp4") ||
              name.endsWith(".avi") ||
              name.endsWith(".mkv"))) {

            System.out.println("Unsupported file type!");
            return;
        }

        DatagramSocket socket = new DatagramSocket();

        InetAddress address = InetAddress.getByName(ip);

        // Send file name and file size
        String info = file.getName() + "|" + file.length();

        byte[] infoData = info.getBytes();

        DatagramPacket infoPacket =
            new DatagramPacket(infoData, infoData.length,
                               address, 5000);

        socket.send(infoPacket);

        // Send file data
        FileInputStream fis = new FileInputStream(file);

        byte[] buffer = new byte[1024];

        int bytesRead;

        while ((bytesRead = fis.read(buffer)) != -1) {

            DatagramPacket packet =
                new DatagramPacket(buffer, bytesRead,
                                   address, 5000);

            socket.send(packet);
        }

        fis.close();
        socket.close();
        sc.close();

        System.out.println("File sent successfully!");
    }
}
