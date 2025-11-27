// // 7.Write a java program the RC4 logic using cryptography; encrypt the text "Hello World" using RC4. Create your own key using java key tool? 

// import java.util.Base64;
// import java.util.Scanner;

// public class p7_RC4 {

//     private byte[] S = new byte[256];
//     private int x = 0;
//     private int y = 0;
    
//     // Constructor to initialize the key
//     public p7_RC4(byte[] key) {
//         init(key);
//     }
    
//     // Initialize the permutation in the array S
//     private void init(byte[] key) {
//         int keyLength = key.length;
//         for (int i = 0; i < 256; i++) {
//             S[i] = (byte) i;
//         }
//         int j = 0;
//         for (int i = 0; i < 256; i++) {
//             j = (j + S[i] + key[i % keyLength]) & 0xFF;
//             swap(i, j);
//         }
//     }
    
//     // Swap elements in the array S
//     private void swap(int i, int j) {
//         byte temp = S[i];
//         S[i] = S[j];
//         S[j] = temp;
//     }
    
//     // Generate the key stream and perform encryption/decryption
//     public byte[] encrypt(byte[] plaintext) {
//         byte[] ciphertext = new byte[plaintext.length];
//         for (int i = 0; i < plaintext.length; i++) {
//             ciphertext[i] = (byte) (plaintext[i] ^ keyItem());
//         }
//         return ciphertext;
//     }
    
//     // Generate the next byte of the key stream
//     private byte keyItem() {
//         x = (x + 1) & 0xFF;
//         y = (y + S[x]) & 0xFF;
//         swap(x, y);
//         return S[(S[x] + S[y]) & 0xFF];
//     }

//     public static void main(String... rc4Algo) {
//         String keyString;
//         String plaintext;
        
//         try(Scanner sc = new Scanner(System.in)){
//             System.out.print("Enter encryption key:");
//             keyString = sc.nextLine();

//             System.out.print("Enter Plain text :");
//             plaintext = sc.nextLine();
//         }

//         // Create RC4 instance with the key 
//         p7_RC4 rc4 = new p7_RC4(keyString.getBytes());
//         byte[] ciphertext = rc4.encrypt(plaintext.getBytes());
        
//         p7_RC4 rc4Decrypt = new p7_RC4(keyString.getBytes());
//         byte[] decrypted = rc4Decrypt.encrypt(ciphertext);

        
//         System.out.println("Original : " + plaintext);
//         System.out.println("Encrypted: " + Base64.getEncoder().encodeToString(ciphertext));
//         System.out.println("Decrypted: " + new String(decrypted));

//     }
// }


import java.util.Base64;

public class p7_RC4{

    private int[] S = new int[256];
    private int[] T = new int[256];


    // Key Scheduling Algorithm (KSA)
    public p7_RC4(byte[] key) {
        int keyLen = key.length;

        // Step 1: Initialize S[0..255]
        for (int k = 0; k < 256; k++) {
            S[k] = k;
            T[k] = key[k % keyLen];
        }

        // Step 2: Scramble S[] using key bytes (KSA)
        int j = 0;
        for (int k = 0; k < 256; k++) {
            j = (j + S[k] + T[k]) % 256;
            swap(k, j);
        }
    }

    // Swap
    private void swap(int a, int b) {
        int temp = S[a];
        S[a] = S[b];
        S[b] = temp;
    }

    // PRGA – generate keystream and XOR to encrypt/decrypt
    public byte[] encrypt(byte[] data) {
        byte[] result = new byte[data.length];
        int i = 0, j = 0;

        for (int k = 0; k < data.length; k++) {
            i = (i + 1) % 256;
            j = (j + S[i]) % 256;

            swap(i, j);

            int t = (S[i] + S[j]) % 256;
            int keyStreamByte = S[t];

            result[k] = (byte) (data[k] ^ keyStreamByte);
        }
        return result;
    }

    public static void main(String[] args) {

        String key = "mySecretKey";
        String plaintext = "Hello World";

        // Create RC4 cipher
        p7_RC4 rc4 = new p7_RC4(key.getBytes());

        // Encrypt
        byte[] encrypted = rc4.encrypt(plaintext.getBytes());

        // Decrypt (new RC4 object because RC4 internal state resets)
        p7_RC4 rc4Again = new p7_RC4(key.getBytes());
        byte[] decrypted = rc4Again.encrypt(encrypted);

        // Print results
        System.out.println("Original : " + plaintext);
        System.out.println("Encrypted (Base64): " + Base64.getEncoder().encodeToString(encrypted));
        System.out.println("Decrypted : " + new String(decrypted));
    }
}
