package com.me;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class WriteObjects {
    static void main() {

        Person p = new Person("Mohammad", 23, "secret123");

        System.out.println("Before serialization: " + p);

        try {
            // open a file called data.ser to write into
            FileOutputStream fs = new FileOutputStream("data.ser");

            // wrap it with ObjectOutputStream to get serialization power
            ObjectOutputStream os = new ObjectOutputStream(fs);

            // write a plain integer first
            os.writeInt(42);

            // write the Person object
            os.writeObject(p);

            // always close when done
            os.close();

            System.out.println("Serialization done. Check your module folder for data.ser");

        } catch (IOException e) {
            System.out.println("Error: " + e);
        }

    }
}
