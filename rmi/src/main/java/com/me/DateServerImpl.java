package com.me;
import java.rmi.*;
import java.rmi.server.*;
import java.util.Date;

// Servant — implements the remote interface AND extends UnicastRemoteObject
public class DateServerImpl extends UnicastRemoteObject implements DateServer {

    // Constructor MUST throw RemoteException — required by UnicastRemoteObject
    public DateServerImpl() throws RemoteException {
        // nothing needed here — UnicastRemoteObject handles setup
    }

    // The actual implementation of the remote method
    public Date getDate() throws RemoteException {
        System.out.println("Client called getDate()!");
        return new Date(); // returns current date/time
    }

    public String getName() throws RemoteException {
        System.out.println("Client called getName()!");
        return "My Little Object";
    }

    public static void main(String[] args) {
        try {
            // Start the rmiregistry programmatically
            // So we don't need to run it separately from terminal
            java.rmi.registry.LocateRegistry.createRegistry(1099);
            System.out.println("Registry started on port 1099");

            DateServerImpl dateServer = new DateServerImpl();
            Naming.rebind("myLittleObject", dateServer);
            System.out.println("Server started and registered!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
