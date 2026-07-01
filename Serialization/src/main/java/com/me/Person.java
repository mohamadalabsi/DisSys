package com.me;

import java.io.Serializable;

public class Person implements Serializable {
    private static final long serialVersionUID = 1L;

    String name;
    int age;
    transient String password; // we don't want this serialized

    public Person(String name, int age, String password) {
        this.name = name;
        this.age = age;
        this.password = password;
    }

    public String toString() {
        return "Person{name=" + name + ", age=" + age + ", password=" + password + "}";
    }


}
