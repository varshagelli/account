package Account_management;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

public class UpdateDetailsTests {

    AccountManager manager = new AccountManager();

    @Before
    public void setup() {
        manager.createAccount("John", "john@example.com", "securePass");
    }

    @Test
    public void testValidUpdate() {
        assertEquals("Details updated", manager.updateDetails("john@example.com", "Johnny", "1234567890"));
    }

    @Test
    public void testInvalidEmailFormat() {
        assertEquals("Error: Email not found", manager.updateDetails("user@com", "Johnny", "1234567890"));
    }

    @Test
    public void testNoChangesMade() {
        assertEquals("Details updated", manager.updateDetails("john@example.com", "John", "1234567890"));
    }

    @Test
    public void testEmptyMandatoryFields() {
        assertEquals("Error: Name cannot be empty", manager.updateDetails("john@example.com", "", "1234567890"));
    }

    @Test
    public void testSpecialCharactersInAddress() {
        assertEquals("Details updated", manager.updateDetails("john@example.com", "John", "#123 Main St."));
    }
}
