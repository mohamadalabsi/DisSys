package com.me.udp;
import java.net.*;
import java.io.*;

public class UDPServer {
    public static void main(String[] args) {
        System.out.println("The server is running...");
        try {
            // Bind to port 6789 — waits for packets on this port
            DatagramSocket aSocket = new DatagramSocket(6789);

            byte[] buffer = new byte[1000];

            // Infinite loop — server runs forever, handling requests
            while (true) {
                // Prepare a packet to receive into
                DatagramPacket request = new DatagramPacket(buffer, buffer.length);

                // Block here until a packet arrives
                aSocket.receive(request);

                System.out.println("Request received: " + new String(request.getData()));

                // Echo the same data back to whoever sent it
                // request.getAddress() = client's IP
                // request.getPort()    = client's port
                DatagramPacket reply = new DatagramPacket(
                        request.getData(),
                        request.getLength(),
                        request.getAddress(), // send back to client
                        request.getPort()
                );

                aSocket.send(reply);
            }

        } catch (SocketException e) {
            System.out.println("Socket: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("IO: " + e.getMessage());
        }
    }
}
