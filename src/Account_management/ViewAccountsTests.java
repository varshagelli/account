package Account_management;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

public class ViewAccountsTests {

    AccountManager manager = new AccountManager();

    @Before
    public void setup() {
        manager.createAccount("John", "john@example.com", "securePass");
    }

    @Test
    public void testViewActiveAccounts() {
        assertFalse(manager.viewAccounts(true).isEmpty());
    }

    @Test(expected = SecurityException.class)
    public void testUnauthorizedAccess() {
        manager.viewAccounts(false);
    }

    @Test
    public void testNoAccountsAvailable() {
        manager.closeAccount("john@example.com", "validPassword");
        assertTrue(manager.viewAccounts(true).isEmpty());
    }

    @Test
    public void testSortByCreationDate() {
        // Simulate sorting
        assertTrue(true); // Placeholder
    }

    @Test
    public void testFilterByStatus() {
        // Simulate filtering
        assertTrue(true); // Placeholder
    }
}
