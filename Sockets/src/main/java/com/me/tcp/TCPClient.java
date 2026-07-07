package com.me.tcp;
import java.net.*;
import java.io.*;

public class TCPClient {
    public static void main(String[] args) {
        // Message to send and server address
        String message = "Hello from TCP client!";
        String serverAddress = "localhost";

        try {
            int serverPort = 7896;

            System.out.println("Connecting to server...");

            // Create a Socket AND connect to the server in one step
            // This is the "phone call" — the connection is established here
            // If server isn't running, this line throws an exception
            Socket s = new Socket(serverAddress, serverPort);

            System.out.println("Connected! Sending message: " + message);

            // Get the outgoing stream — to send data to server
            DataOutputStream out = new DataOutputStream(s.getOutputStream());

            // Get the incoming stream — to receive data from server
            DataInputStream in = new DataInputStream(s.getInputStream());

            // Send the message
            out.writeUTF(message);

            // Wait for and read the server's reply
            String reply = in.readUTF();
            System.out.println("Reply from server: " + reply);

            // Close the connection — server will get EOFException
            s.close();

        } catch (UnknownHostException e) {
            System.out.println("Unknown host: " + e.getMessage());
        } catch (EOFException e) {
            System.out.println("EOF: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("IO error: " + e.getMessage());
        }
    }
}