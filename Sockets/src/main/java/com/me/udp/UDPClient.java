package com.me.udp;
import java.net.*;
import java.io.*;

public class UDPClient {
    public static void main(String args[]) {
        // args[0] = the message to send
        // args[1] = the server's hostname/IP
        try {
            System.out.println("Message: " + args[0]);

            // Create a socket — OS assigns a random available port
            DatagramSocket aSocket = new DatagramSocket();

            // Convert the message String into bytes
            // (network only understands bytes, not Java Strings)
            byte[] m = args[0].getBytes();

            // Look up the server's IP address by hostname
            InetAddress aHost = InetAddress.getByName(args[1]);

            int serverPort = 6789;

            // Pack the bytes + destination (IP + port) into a packet
            DatagramPacket request = new DatagramPacket(m, m.length, aHost, serverPort);

            // Fire and forget — send the packet
            aSocket.send(request);

            // Prepare a buffer to receive the reply (max 1000 bytes)
            byte[] buffer = new byte[1000];
            DatagramPacket reply = new DatagramPacket(buffer, buffer.length);

            // Wait (block) until a reply arrives
            aSocket.receive(reply);

            // Convert the received bytes back into a String and print
            System.out.println("Reply: " + new String(reply.getData()));

            aSocket.close();

        } catch (SocketException e) {
            System.out.println("Socket: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("IO: " + e.getMessage());
        }
    }
}