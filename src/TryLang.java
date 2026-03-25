import java.util.Scanner;
import java.util.Random;


public class TryLang {

    // i used vigenere cipher
    // XOR-based encryption with key expansion
    // Key length validation
    // Random key generator

        // Utility method to expand key to match message length
        public static String expandKey(String message, String key) {
            StringBuilder expandedKey = new StringBuilder();
            int keyLen = key.length();
            for (int i = 0; i < message.length(); i++) {
                expandedKey.append(key.charAt(i % keyLen));
            }
            return expandedKey.toString();
        }

        // Encrypt using XOR with expanded key
        public static String encrypt(String message, String key) {
            String expandedKey = expandKey(message, key);
            StringBuilder cipherText = new StringBuilder();

            System.out.println("\nEncryption process:");
            for (int i = 0; i < message.length(); i++) {
                char mChar = message.charAt(i);
                char kChar = expandedKey.charAt(i);
                char cChar = (char) (mChar ^ kChar); // XOR operation
                cipherText.append(cChar);

                System.out.printf("'%c' XOR '%c' = %d -> '%c'\n", mChar, kChar, (int)cChar, cChar);
            }
            return cipherText.toString();
        }

        // Decrypt using XOR (symmetric)
        public static String decrypt(String cipherText, String key) {
            String expandedKey = expandKey(cipherText, key);
            StringBuilder plainText = new StringBuilder();

            System.out.println("\nDecryption process:");
            for (int i = 0; i < cipherText.length(); i++) {
                char cChar = cipherText.charAt(i);
                char kChar = expandedKey.charAt(i);
                char mChar = (char) (cChar ^ kChar); // XOR operation
                plainText.append(mChar);

                System.out.printf("'%c' XOR '%c' = %d -> '%c'\n", cChar, kChar, (int)mChar, mChar);
            }
            return plainText.toString();
        }

        // Simple key validation
        public static boolean validateKey(String key) {
            if (key.isEmpty()) {
                System.out.println("Key cannot be empty!");
                return false;
            }
            if (key.length() < 3) {
                System.out.println("Key should be at least 3 characters long.");
                return false;
            }
            return true;
        }

        public static void main(String[] args) {
            Scanner scan = new Scanner(System.in);
            Random random = new Random();

            // Input message
            System.out.println("Enter a message:");
            String message = scan.nextLine();

            // Input key
            String key;
            do {
                System.out.println("Enter a key (or leave blank for random key):");
                key = scan.nextLine();
                if (key.isEmpty()) {
                    // generate random key
                    key = "";
                    for (int i = 0; i < 8; i++) { // 8-character random key
                        key += (char) (random.nextInt(26) + 'A');
                    }
                    System.out.println("Random key generated: " + key);
                }
            } while (!validateKey(key));

            // Encrypt
            String cipherText = encrypt(message, key);
            System.out.println("\nCiphertext: " + cipherText);

            // Decrypt
            String recoveredMessage = decrypt(cipherText, key);
            System.out.println("\nRecovered message: " + recoveredMessage);
        }
    }

