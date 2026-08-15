package org.example;

import org.springframework.stereotype.Component;

 // @Component
/*We can not use component annotation here as we are using primitive data types. Spring doesn't
 know what value it has to pass in the constructor at the time of object creation.  */
public class User {
private int age;
private String name;

    public User(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }
}
