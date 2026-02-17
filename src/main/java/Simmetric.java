import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import java.security.NoSuchAlgorithmException;

public class Simmetric {
    public static void main(String[] args) {
        //Genero la clave
        String algorithm = "AES";

        SecretKey key = generateKey(algorithm);

        //Cifrar un mensaje
        String message = "Voy a aprobar PSP";
        byte[] ciphered = cipherMessage(message, key, algorithm);
        System.out.println(new String(ciphered));

        //Descifrar un mensaje
        String decrypted = decipherMessage(ciphered, key, algorithm);
        System.out.println(decrypted);
    }

    private static String decipherMessage(byte[] ciphered, SecretKey key, String algorithm) {
        String message = null;
        try {
            Cipher cipher = Cipher.getInstance(algorithm);
            cipher.init(Cipher.DECRYPT_MODE, key);
            message = new String(cipher.doFinal(ciphered));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return message;
    }

    private static byte[] cipherMessage(String message, SecretKey key, String algorithm) {
        byte[] ciphered = null;
        try {
            Cipher cipher = Cipher.getInstance(algorithm);
            cipher.init(Cipher.ENCRYPT_MODE, key);
            ciphered = cipher.doFinal(message.getBytes());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ciphered;
    }

    public static SecretKey generateKey(String algorithm) {
        SecretKey secretKey = null;
        try {
            KeyGenerator keyGen = KeyGenerator.getInstance(algorithm);
            secretKey = keyGen.generateKey();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        return secretKey;
    }
}
