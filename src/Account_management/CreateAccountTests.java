package Account_management;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class CreateAccountTests {

    AccountManager manager = new AccountManager();

    @Test
    public void testValidAccountCreation() {
        assertEquals("Account created successfully", manager.createAccount("John", "john@example.com", "securePass"));
    }

    @Test
    public void testMissingFields() {
        assertEquals("Error: Mandatory fields missing", manager.createAccount("", "", ""));
    }

    @Test
    public void testDuplicateEmail() {
        manager.createAccount("John", "john@example.com", "securePass");
        assertEquals("Email already exists", manager.createAccount("Jane", "john@example.com", "securePass"));
    }

    @Test
    public void testWeakPassword() {
        assertEquals("Password rejected", manager.createAccount("John", "john@example.com", "123"));
    }

    @Test
    public void testSpecialCharactersInName() {
        assertEquals("Account created successfully", manager.createAccount("John@Doe", "john2@example.com", "securePass"));
    }
}

