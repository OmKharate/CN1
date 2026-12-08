import java.net.*;
import java.io.*;
import java.util.Scanner;
import java.net.*;
import java.io.*;

public class UDPReceiver {

    public static void main(String[] args) throws Exception {

        DatagramSocket socket = new DatagramSocket(5000);

        System.out.println("Waiting for file...");

        // Receive file information
        byte[] infoBuffer = new byte[1024];

        DatagramPacket infoPacket =
            new DatagramPacket(infoBuffer, infoBuffer.length);

        socket.receive(infoPacket);

        String info = new String(
            infoPacket.getData(), 0, infoPacket.getLength()
        );

        String[] details = info.split("\\|", 2);

        String fileName = details[0];
        long fileSize = Long.parseLong(details[1]);

        System.out.println("Receiving: " + fileName);

        // Receive file data
        FileOutputStream fos =
            new FileOutputStream("received_" + fileName);

        long received = 0;

        while (received < fileSize) {

            byte[] buffer = new byte[1024];

            DatagramPacket packet =
                new DatagramPacket(buffer, buffer.length);

            socket.receive(packet);

            fos.write(packet.getData(), 0, packet.getLength());

            received += packet.getLength();
        }

        fos.close();
        socket.close();

        System.out.println("File received successfully!");
        System.out.println("Saved as: received_" + fileName);
    }
}
