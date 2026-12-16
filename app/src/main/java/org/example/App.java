
package org.example;

public class App {

    public String getStudentMessage() {
        return "Welcome to Group 2 Software Engineering!";
    }

    public static void main(String[] args) {
        App app = new App();

        System.out.println(app.getStudentMessage());
    }
}
