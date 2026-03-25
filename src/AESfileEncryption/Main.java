package AESfileEncryption;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.*;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Scanner;


public class Main {
    public static SecretKeySpec getKeyFromPassword(String password) throws Exception{
        MessageDigest sha = MessageDigest.getInstance("SHA-256"); // 256 hashing

        //convert pass into bytes and hast it
        byte[] key = sha.digest(password.getBytes("UTF-8"));

        key = Arrays.copyOf(key, 16);

        return new SecretKeySpec(key, "AES");
    }


    public static void EncryptFile(String inputFile, String outputFile, String password) {
        try {
            SecretKeySpec key = getKeyFromPassword(password); //generate aes key
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding"); //aes cipher

            byte[] iv = new byte[16];

            SecureRandom secureRandom = new SecureRandom();// random generator
            secureRandom.nextBytes(iv);

            IvParameterSpec spec = new IvParameterSpec(iv);
            cipher.init(cipher.ENCRYPT_MODE, key, spec);

            FileInputStream fileInput = new FileInputStream(inputFile);
            FileOutputStream fileOutput = new FileOutputStream(outputFile);

            fileOutput.write(iv);
            byte[] buffer = new byte[64];
            int bytesRead;

            while ((bytesRead = fileInput.read(buffer)) != -1) {
                byte[] output = cipher.update(buffer, 0, bytesRead);
                if (output != null) fileOutput.write(output);
            }

            byte[] outputBytes = cipher.doFinal();
            if (outputBytes != null) fileOutput.write(outputBytes);

            fileInput.close();
            fileOutput.close();

            System.out.println("File encrypted successfully!");

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void decryptFile(String inputFile, String outputFile, String password) {
        try {
            SecretKeySpec key = getKeyFromPassword(password);

            FileInputStream fis = new FileInputStream(inputFile);

            // Read IV from file
            byte[] iv = new byte[16];
            fis.read(iv);
            IvParameterSpec ivSpec = new IvParameterSpec(iv);

            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(Cipher.DECRYPT_MODE, key, ivSpec);

            FileOutputStream fos = new FileOutputStream(outputFile);

            byte[] buffer = new byte[64];
            int bytesRead;

            while ((bytesRead = fis.read(buffer)) != -1) {
                byte[] output = cipher.update(buffer, 0, bytesRead);
                if (output != null) fos.write(output);
            }

            byte[] outputBytes = cipher.doFinal();
            if (outputBytes != null) fos.write(outputBytes);

            fis.close();
            fos.close();

            System.out.println("File decrypted successfully!");

        } catch (Exception e) {
            System.out.println("Decryption error (wrong password or file corrupted).");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nAES FILE ENCRYPTION TOOL");
            System.out.println("1. Encrypt File");
            System.out.println("2. Decrypt File");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            if (choice == 1) {
                System.out.print("Enter input file path: ");
                String input = scanner.nextLine();

                System.out.print("Enter output file path: ");
                String output = scanner.nextLine();

                System.out.print("Enter password: ");
                String password = scanner.nextLine();

                EncryptFile(input, output, password);

            } else if (choice == 2) {
                System.out.print("Enter encrypted file path: ");
                String input = scanner.nextLine();

                System.out.print("Enter output file path: ");
                String output = scanner.nextLine();

                System.out.print("Enter password: ");
                String password = scanner.nextLine();

                decryptFile(input, output, password);

            } else if (choice == 3) {
                System.out.println("Exiting...");
                break;

            } else {
                System.out.println("Invalid choice!");
            }
        }

        scanner.close();



    }
}
