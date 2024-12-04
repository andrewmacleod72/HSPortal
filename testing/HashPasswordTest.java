import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class HashPasswordTest {

    @Test
    public void testHash_ValidPassword() {
        // Arrange
        String password = "Password";

        // Act
        String hashedPassword = HashPassword.hash(password);

        // Assert
        assertNotNull(hashedPassword, "Hashed password should not be null");
        assertEquals(64, hashedPassword.length(), "Hashed password should be 64 characters long");
    }

    @Test
    public void testHash_EmptyPassword() {
        String password = "";


        String hashedPassword = HashPassword.hash(password);


        assertNotNull(hashedPassword, "Hashed password for empty input should not be null");
        assertEquals(64, hashedPassword.length(), "Hashed password for empty input should be 64 characters long");
    }

    @Test
    public void testHash_NullPassword() {

        String password = null;


        Exception exception = assertThrows(NullPointerException.class, () -> {
            HashPassword.hash(password);
        });
        assertEquals("Cannot invoke \"String.getBytes()\" because \"password\" is null", exception.getMessage());
    }

    @Test
    public void testHash_Consistency() {

        String password = "consistentPassword";

        String hash1 = HashPassword.hash(password);
        String hash2 = HashPassword.hash(password);

        assertEquals(hash1, hash2, "Hashing the same password should return the same hash");
    }

    @Test
    public void testHash_DifferentPasswords() {

        String password1 = "passwordOne";
        String password2 = "passwordTwo";

        String hash1 = HashPassword.hash(password1);
        String hash2 = HashPassword.hash(password2);

        assertNotEquals(hash1, hash2, "Hashing different passwords should produce different hashes");
    }
}
