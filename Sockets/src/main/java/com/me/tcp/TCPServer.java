package com.me.tcp;
import java.net.*;
import java.io.*;

public class TCPServer {
    public static void main(String[] args) {
        try {
            System.out.println("Server is running, waiting for connections...");

            int serverPort = 7896;

            //! Create a ServerSocket that listens on port 7896
            // This is NOT the socket that talks to clients
            // It only exists to ACCEPT incoming connections
            ServerSocket listenSocket = new ServerSocket(serverPort);

            // Run forever — keep accepting new clients
            while (true) {
                // BLOCK here until a client connects
                // When one does, accept() returns a brand new Socket
                // specifically for that one client
                Socket clientSocket = listenSocket.accept();

                System.out.println("New client connected: "
                        + clientSocket.getInetAddress());

                // Hand this client off to a Connection thread
                // The main thread immediately comes back here
                // to wait for the NEXT client
                Connection c = new Connection(clientSocket);
            }

        } catch (IOException e) {
            System.out.println("IO error: " + e.getMessage());
        }
    }
}