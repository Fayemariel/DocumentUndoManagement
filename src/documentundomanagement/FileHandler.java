package documentundomanagement;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.security.GeneralSecurityException;

/**
 * Reads and writes document files, plain (.txt) or encrypted (.enc).
 */
public class FileHandler {

    public static final String ENCRYPTED_EXTENSION = ".enc";
    public static final String TEXT_EXTENSION = ".txt";

    public static boolean isEncryptedFile(File file) {
        return file.getName().toLowerCase().endsWith(ENCRYPTED_EXTENSION);
    }

    public static void writeText(File file, String text) throws IOException {
        Files.write(file.toPath(), text.getBytes(StandardCharsets.UTF_8));
    }

    public static String readText(File file) throws IOException {
        return new String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8);
    }

    public static void writeEncrypted(File file, String text, char[] password)
            throws IOException, GeneralSecurityException {
        Files.write(file.toPath(), CryptoUtil.encrypt(text, password));
    }

    public static String readEncrypted(File file, char[] password)
            throws IOException, GeneralSecurityException {
        return CryptoUtil.decrypt(Files.readAllBytes(file.toPath()), password);
    }
}