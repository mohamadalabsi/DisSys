package com.me.tcp;
import java.net.*;
import java.io.*;

public class Connection extends Thread {
    DataInputStream in;
    DataOutputStream out;
    Socket clientSocket;

    // Constructor — called when TCPServer does new Connection(clientSocket)
    public Connection(Socket aClientSocket) {
        try {
            clientSocket = aClientSocket;

            // Set up a stream to SEND data to this specific client
            out = new DataOutputStream(clientSocket.getOutputStream());

            // Set up a stream to RECEIVE data from this specific client
            in = new DataInputStream(clientSocket.getInputStream());

            // Start this thread immediately
            // This calls run() concurrently
            this.start();

        } catch (IOException e) {
            System.out.println("Connection error: " + e.getMessage());
        }
    }

    // This runs concurrently in its own thread
    public void run() {
        try {
            // Read the message the client sent
            String data = in.readUTF();
            System.out.println("Received from client: " + data);

            // Echo it straight back
            out.writeUTF(data);
            System.out.println("Echoed back: " + data);

        } catch (EOFException e) {
            System.out.println("Client disconnected: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("IO error: " + e.getMessage());
        }
    }
}