package documentundomanagement;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/**
 * Encryption helpers.
 *  - Files:     AES-256 in GCM mode, key derived from a password (PBKDF2).
 *  - Passwords: PBKDF2 hash with a random salt (never stored in plain text).
 */
public class CryptoUtil {

    private static final byte[] MAGIC = {'D', 'U', 'M', '1'}; // marks our encrypted files
    private static final int SALT_LENGTH = 16;
    private static final int IV_LENGTH = 12;
    private static final int ITERATIONS = 65536;
    private static final int KEY_BITS = 256;
    private static final int TAG_BITS = 128;

    private static final SecureRandom RANDOM = new SecureRandom();

    // ---------- file encryption ----------

    // File layout: MAGIC + salt + iv + encrypted bytes
    public static byte[] encrypt(String plainText, char[] password)
            throws GeneralSecurityException {

        byte[] salt = randomBytes(SALT_LENGTH);
        byte[] iv = randomBytes(IV_LENGTH);

        SecretKey key = new SecretKeySpec(deriveKey(password, salt), "AES");
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(Cipher.ENCRYPT_MODE, key, new GCMParameterSpec(TAG_BITS, iv));

        byte[] cipherText = cipher.doFinal(plainText.getBytes(StandardCharsets.UTF_8));

        ByteBuffer out = ByteBuffer.allocate(
                MAGIC.length + SALT_LENGTH + IV_LENGTH + cipherText.length);
        out.put(MAGIC).put(salt).put(iv).put(cipherText);

        return out.array();
    }

    public static String decrypt(byte[] data, char[] password)
            throws GeneralSecurityException {

        int headerLength = MAGIC.length + SALT_LENGTH + IV_LENGTH;

        if (data.length <= headerLength) {
            throw new GeneralSecurityException("This is not an encrypted document file.");
        }

        ByteBuffer in = ByteBuffer.wrap(data);

        byte[] magic = new byte[MAGIC.length];
        in.get(magic);
        if (!java.util.Arrays.equals(magic, MAGIC)) {
            throw new GeneralSecurityException("This is not an encrypted document file.");
        }

        byte[] salt = new byte[SALT_LENGTH];
        byte[] iv = new byte[IV_LENGTH];
        in.get(salt);
        in.get(iv);

        byte[] cipherText = new byte[in.remaining()];
        in.get(cipherText);

        SecretKey key = new SecretKeySpec(deriveKey(password, salt), "AES");
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(Cipher.DECRYPT_MODE, key, new GCMParameterSpec(TAG_BITS, iv));

        try {
            return new String(cipher.doFinal(cipherText), StandardCharsets.UTF_8);
        } catch (AEADBadTagException ex) {
            throw new GeneralSecurityException("Wrong password, or the file was changed.");
        }
    }

    // ---------- password hashing (for login) ----------

    public static byte[] generateSalt() {
        return randomBytes(SALT_LENGTH);
    }

    public static byte[] hashPassword(char[] password, byte[] salt)
            throws GeneralSecurityException {
        return deriveKey(password, salt);
    }

    // ---------- helpers ----------

    private static byte[] deriveKey(char[] password, byte[] salt)
            throws GeneralSecurityException {

        PBEKeySpec spec = new PBEKeySpec(password, salt, ITERATIONS, KEY_BITS);

        try {
            SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            return factory.generateSecret(spec).getEncoded();
        } finally {
            spec.clearPassword();
        }
    }

    private static byte[] randomBytes(int length) {
        byte[] bytes = new byte[length];
        RANDOM.nextBytes(bytes);
        return bytes;
    }
}