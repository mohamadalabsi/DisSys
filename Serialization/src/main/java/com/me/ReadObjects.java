package com.me;


import java.io.*;

public class ReadObjects {
    static void main(){
        try {
            // open the same file for reading
            FileInputStream fs = new FileInputStream("data.ser");

            // wrap it with ObjectInputStream
            ObjectInputStream is = new ObjectInputStream(fs);

            // read in the SAME ORDER we wrote
            int i = is.readInt();
            System.out.println("Integer: " + i); // should print 42

            // readObject returns Object, must cast to Person
            Person p = (Person) is.readObject();
            System.out.println("After deserialization: " + p);
            // notice: password will be null because it was transient

            is.close();

        } catch (ClassNotFoundException e) {
            System.out.println("Class not found: " + e);
        } catch (IOException e) {
            System.out.println("IO Error: " + e);
        }
    }
}