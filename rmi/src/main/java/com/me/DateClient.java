package com.me;
import java.rmi.Naming;
import java.util.Date;

public class DateClient {
    public static void main(String[] args) {
        // args[0] = server's hostname or IP
      //  if (args.length != 1)
      //      throw new IllegalArgumentException("Pass server hostname as argument");

        try {
            // Look up the remote object in the registry
            // "rmi://hostname/objectName"
            // This returns a Stub — looks like DateServer but is actually remote
            DateServer dateServer = (DateServer) Naming.lookup(
                    "rmi://localhost/myLittleObject"
            );

            // Call the remote method — looks completely local!
            // But this actually goes over the network
            Date when = dateServer.getDate();

            System.out.println("Date from server: " + when);

            String name = dateServer.getName();
            System.out.println("Name from server: " + name);

        } catch (Exception e) {
            System.out.println("Client error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
