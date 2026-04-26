import java.util.Scanner;
import services.AuthService;
import services.FileService;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AuthService authService = new AuthService();
        FileService fileService = new FileService();

        while (true) {
            System.out.println("\n1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    authService.register(scanner);
                    break;
                case 2:
                    String user = authService.login(scanner);
                    if (user != null) {
                        userMenu(scanner, user, fileService);
                    }
                    break;
                case 3:
                    System.exit(0);
            }
        }
    }

    public static void userMenu(Scanner scanner, String username, FileService fileService) {
        while (true) {
            System.out.println("\n1. Upload File");
            System.out.println("2. Download File");
            System.out.println("3. List Files");
            System.out.println("4. Logout");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    fileService.uploadFile(scanner, username);
                    break;
                case 2:
                    fileService.downloadFile(scanner, username);
                    break;
                case 3:
                    fileService.listFiles(username);
                    break;
                case 4:
                    return;
            }
        }
    }
}