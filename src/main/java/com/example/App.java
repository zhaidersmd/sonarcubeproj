package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Random;

public class App {

    // ❌ Hardcoded credentials (Security Hotspot / Vulnerability)
    private static final String PASSWORD = "admin123";

    public static void main(String[] args) {
        System.out.println("Starting SonarQube Demo...");

        // ❌ BUG: Possible NullPointerException
        String msg = null;
        if (msg.equals("hello")) {   // NPE here
            System.out.println("This will never run");
        }

        // ❌ CODE SMELL: Magic number & duplicated code
        int score = 85;
        if (score > 80) {
            System.out.println("High score!");
        }
        if (score > 80) { // duplicated block (duplication)
            System.out.println("High score again!");
        }

        // ❌ SQL Injection (Severe Vulnerability)
        String userInput = "john'; DROP TABLE users; --";
        unsafeSqlQuery(userInput);

        // ❌ High cyclomatic complexity (Maintainability issue)
        complexMethod(10);

        // ❌ Random used for security purposes (Security hotspot)
        Random random = new Random();
        int otp = random.nextInt(999999);
        System.out.println("Generated OTP: " + otp);

        // ❌ Unused variable (Code smell)
        int unusedVar = 100;
    }

    public static void unsafeSqlQuery(String input) {
        try {
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/test", "root", PASSWORD);

            Statement stmt = conn.createStatement();

            // ❌ SQL injection vulnerability
            String query = "SELECT * FROM users WHERE name = '" + input + "'";
            stmt.execute(query);

            System.out.println("Executed query: " + query);

            conn.close();
        } catch (Exception e) {
            // ❌ Empty catch (code smell)
        }
    }

    // ❌ Highly complex & deeply nested code
    public static void complexMethod(int x) {
        if (x > 0) {
            if (x > 5) {
                if (x > 8) {
                    System.out.println("Very large number");
                } else {
                    System.out.println("Between 6 and 8");
                }
            } else {
                if (x == 3) {
                    System.out.println("Three");
                } else {
                    System.out.println("Between 1 and 5");
                }
            }
        } else {
            System.out.println("Negative");
        }
    }
}

