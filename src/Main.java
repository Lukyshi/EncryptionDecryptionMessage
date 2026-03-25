import java.util.Scanner;
import java.util.Random;


public class Main {
    // security :
    // key length validation
    // random key generator

    // Vigenère Cipher for cipher
    // use XOR-based encryption with key expansion as algorithm

    public static void main(String[] args) {
        var scan = new Scanner(System.in);
        var random = new Random();


        // input message
        System.out.println("Put a message :");
        String message = scan.nextLine();

        // encryption key
        System.out.println("key :");
        String key = random.toString();


        // class for enrypt
        // class for decrypt
        // ciphertext output
        // recovered plain text



    }
}