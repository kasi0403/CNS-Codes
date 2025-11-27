import java.util.*;
import javax.crypto.*;
public class P6 {

    public static String encrypt(String text, SecretKey key) throws Exception{
        Cipher c = Cipher.getInstance("AES");
        c.init(Cipher.ENCRYPT_MODE, key);
        byte[] en = c.doFinal(text.getBytes());
        return Base64.getEncoder().encodeToString(en);
    }

    public static String decrypt(String cipher, SecretKey key) throws Exception{
        Cipher c = Cipher.getInstance("AES");
        c.init(Cipher.DECRYPT_MODE,key);
        byte[] de = c.doFinal(Base64.getDecoder().decode(cipher));
        return new String(de);
    }
    public static void main(String[] args) {
        try{
            KeyGenerator k = KeyGenerator.getInstance("AES");
            k.init(128);
            SecretKey key =  k.generateKey();
            
            String text = "Hello World!";
            

            String encrypted = encrypt(text,key);
            String decrypted = decrypt(encrypted,key);
            System.out.println("Original Text : "+text);
            System.out.println("Encrypted Text : "+encrypted);
            System.out.println("Decrypted Text : "+decrypted);
        }
        catch(Exception e){
            System.out.println("Error : "+e);
        }
        
    }
}
