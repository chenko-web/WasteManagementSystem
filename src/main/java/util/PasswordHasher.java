package util;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordHasher {
    
    // Salt rounds - higher = more secure but slower (10-12 is recommended)
    private static final int SALT_ROUNDS = 12;
    
    /**
     * Hash a password using BCrypt
     * @param password Plain text password
     * @return Hashed password
     */
    public static String hashPassword(String password) {
        if (password == null || password.isEmpty()) {
            throw new IllegalArgumentException("Password cannot be null or empty");
        }
        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt(SALT_ROUNDS));
        System.out.println("[PasswordHasher] Password hashed successfully");
        return hashedPassword;
    }
    
    /**
     * Verify a password against its hash
     * @param password Plain text password to verify
     * @param hash Hashed password from database
     * @return true if password matches hash, false otherwise
     */
    public static boolean verifyPassword(String password, String hash) {
        if (password == null || hash == null) {
            System.out.println("[PasswordHasher] Password or hash is null");
            return false;
        }
        
        try {
            boolean matches = BCrypt.checkpw(password, hash);
            System.out.println("[PasswordHasher] Password verification: " + (matches ? "✓ MATCH" : "✗ NO MATCH"));
            return matches;
        } catch (IllegalArgumentException e) {
            System.err.println("[PasswordHasher] ✗ Invalid hash format");
            e.printStackTrace();
            return false;
        }
    }
}
