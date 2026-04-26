package services;

import security.EncryptionUtil;
import java.io.*;
import java.util.Scanner;

public class FileService {

    private final String STORAGE_PATH = "storage/";

    public FileService() {
        new File(STORAGE_PATH).mkdirs();
    }

    public void uploadFile(Scanner scanner, String username) {
        try {
            System.out.print("Enter file path: ");
            String path = scanner.nextLine();

            File file = new File(path);
            FileInputStream fis = new FileInputStream(file);

            byte[] data = fis.readAllBytes();
            byte[] encrypted = EncryptionUtil.encrypt(data);

            FileOutputStream fos = new FileOutputStream(STORAGE_PATH + username + "_" + file.getName());
            fos.write(encrypted);

            System.out.println("File uploaded & encrypted!");
        } catch (Exception e) {
            System.out.println("Error uploading file.");
        }
    }

    public void downloadFile(Scanner scanner, String username) {
        try {
            System.out.print("Enter file name: ");
            String fileName = scanner.nextLine();

            FileInputStream fis = new FileInputStream(STORAGE_PATH + username + "_" + fileName);
            byte[] encrypted = fis.readAllBytes();

            byte[] decrypted = EncryptionUtil.decrypt(encrypted);

            FileOutputStream fos = new FileOutputStream("downloaded_" + fileName);
            fos.write(decrypted);

            System.out.println("File decrypted & downloaded!");
        } catch (Exception e) {
            System.out.println("Error downloading file.");
        }
    }

    public void listFiles(String username) {
        File folder = new File(STORAGE_PATH);

        for (File file : folder.listFiles()) {
            if (file.getName().startsWith(username + "_")) {
                System.out.println(file.getName().replace(username + "_", ""));
            }
        }
    }
}