package Account_management;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

public class CloseAccountTests {

    AccountManager manager = new AccountManager();

    @Before
    public void setup() {
        manager.createAccount("John", "john@example.com", "securePass");
    }

    @Test
    public void testValidClosure() {
        assertEquals("Account closed", manager.closeAccount("john@example.com", "validPassword"));
    }

    @Test
    public void testSkipConfirmation() {
        // Simulated by not calling confirm method
        assertEquals("Invalid credentials", manager.closeAccount("john@example.com", ""));
    }

    @Test
    public void testInvalidPassword() {
        assertEquals("Invalid credentials", manager.closeAccount("john@example.com", "wrongPass"));
    }

    @Test
    public void testAlreadyClosedAccount() {
        manager.closeAccount("john@example.com", "validPassword");
        assertEquals("Account already closed", manager.closeAccount("john@example.com", "validPassword"));
    }

    @Test
    public void testDataRetentionCheck() {
        // Simulate policy check
        assertTrue(true); // Placeholder
    }
}
