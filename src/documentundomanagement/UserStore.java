package documentundomanagement;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Base64;
import java.util.List;

/**
 * Stores user accounts in a file. Each line is:  email|salt|passwordHash
 * Passwords are never saved, only a salted PBKDF2 hash of them.
 * File location: <your home folder>/.documentundomanagement/users.txt
 */
public class UserStore {

    private final File file;

    public UserStore() {
        File folder = new File(System.getProperty("user.home"), ".documentundomanagement");
        folder.mkdirs();
        this.file = new File(folder, "users.txt");
    }

    public File getFile() {
        return file;
    }

    public boolean exists(String email) throws IOException {
        return findLine(email) != null;
    }

    // Returns false if the email is already registered
    public boolean register(String email, char[] password) throws IOException {

        if (findLine(email) != null) {
            return false;
        }

        try {
            byte[] salt = CryptoUtil.generateSalt();
            byte[] hash = CryptoUtil.hashPassword(password, salt);

            String line = normalize(email) + "|"
                    + Base64.getEncoder().encodeToString(salt) + "|"
                    + Base64.getEncoder().encodeToString(hash)
                    + System.lineSeparator();

            Files.write(file.toPath(),
                    line.getBytes(StandardCharsets.UTF_8),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);

            return true;

        } catch (GeneralSecurityException ex) {
            throw new IOException("Could not protect the password: " + ex.getMessage(), ex);
        }
    }

    // True only if the email exists and the password matches
    public boolean authenticate(String email, char[] password) {

        try {
            String line = findLine(email);

            if (line == null) {
                return false;
            }

            String[] parts = line.split("\\|");

            if (parts.length != 3) {
                return false;
            }

            byte[] salt = Base64.getDecoder().decode(parts[1]);
            byte[] expected = Base64.getDecoder().decode(parts[2]);
            byte[] actual = CryptoUtil.hashPassword(password, salt);

            return MessageDigest.isEqual(expected, actual);

        } catch (IOException | GeneralSecurityException | IllegalArgumentException ex) {
            return false;
        }
    }

    private String findLine(String email) throws IOException {

        if (!file.exists()) {
            return null;
        }

        String wanted = normalize(email);
        List<String> lines = Files.readAllLines(file.toPath(), StandardCharsets.UTF_8);

        for (String line : lines) {
            int bar = line.indexOf('|');

            if (bar > 0 && line.substring(0, bar).equals(wanted)) {
                return line;
            }
        }

        return null;
    }

    private String normalize(String email) {
        return email.trim().toLowerCase();
    }
}