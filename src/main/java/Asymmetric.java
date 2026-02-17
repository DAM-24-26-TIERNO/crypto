import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import java.security.*;

public class Asymmetric {
    public static void main(String[] args) {
        String algorithm = "RSA";

        //Genero par de claves pública y privada:
        KeyPair keyPair = generateKeys(algorithm);
        PrivateKey privateKey = keyPair.getPrivate();
        PublicKey publicKey = keyPair.getPublic();

        // Cifro (solo serviría para garantizar que he sido yo quien ha dicho esos mensajes: autenticación)
        String message = "Hello World!";
        byte[] encrypted = cypherMessage(privateKey, message, algorithm);
        System.out.println(new String(encrypted));

        // Descifro (para autenticación)
        String decrypted = decypherMessage(publicKey, encrypted, algorithm);
        System.out.println(decrypted);


        // Cifro con pública (esto tiene más sentido que lo anterior)
        encrypted = cypherMessageInverse(publicKey, message, algorithm);

        //Descrifro con privada (tiene más sentido)
        System.out.println(new String(decypherMessageInverse(privateKey, encrypted, algorithm)));
    }

    private static byte[] cypherMessageInverse(PublicKey publicKey, String message, String algorithm) {
        byte[] encrypted = null;
        try {
            Cipher cipher = Cipher.getInstance(algorithm);
            cipher.init(Cipher.ENCRYPT_MODE, publicKey);
            encrypted = cipher.doFinal(message.getBytes());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return encrypted;
    }

    private static String decypherMessageInverse(PrivateKey privateKey, byte[] encrypted, String algorithm) {
        String message = null;
        try {
            Cipher cipher = Cipher.getInstance(algorithm);
            cipher.init(Cipher.DECRYPT_MODE, privateKey);
            byte[] decrypted = cipher.doFinal(encrypted);
            message = new String(decrypted);
        } catch (Exception e) {
            e.getMessage();
        }
        return message;
    }

    private static String decypherMessage(PublicKey publicKey, byte[] encrypted, String algorithm) {
        String message = null;
        try {
            Cipher cipher = Cipher.getInstance(algorithm);
            cipher.init(Cipher.DECRYPT_MODE, publicKey);
            byte[] decrypted = cipher.doFinal(encrypted);
            message = new String(decrypted);
        } catch (Exception e) {
            e.getMessage();
        }
        return message;
    }

    private static byte[] cypherMessage(PrivateKey privateKey, String message, String algorithm) {
        byte[] encrypted = null;
        try {
            Cipher cipher = Cipher.getInstance(algorithm);
            cipher.init(Cipher.ENCRYPT_MODE, privateKey);
            encrypted = cipher.doFinal(message.getBytes());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return encrypted;
    }

    private static KeyPair generateKeys(String algorithm) {
        KeyPair keyPair = null;
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(algorithm);
            keyPair = keyPairGenerator.generateKeyPair();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        return keyPair;
    }
}
