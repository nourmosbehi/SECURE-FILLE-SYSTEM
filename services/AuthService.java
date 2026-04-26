package services;

import security.HashUtil;
import java.util.HashMap;
import java.util.Scanner;

public class AuthService {

    private HashMap<String, String> users = new HashMap<>();

    public void register(Scanner scanner) {
        System.out.print("Username: ");
        String username = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        String hash = HashUtil.hash(password);
        users.put(username, hash);

        System.out.println("User registered!");
    }

    public String login(Scanner scanner) {
        System.out.print("Username: ");
        String username = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        String hash = HashUtil.hash(password);

        if (users.containsKey(username) && users.get(username).equals(hash)) {
            System.out.println("Login successful!");
            return username;
        }

        System.out.println("Invalid credentials!");
        return null;
    }
}