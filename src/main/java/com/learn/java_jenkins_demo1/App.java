package com.learn.java_jenkins_demo1;

import com.learn.java_jenkins_demo1.util.Greetings;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        Greetings greetings = new Greetings();
        System.out.println(greetings.sayHello("Jenkins"));
    }
}
