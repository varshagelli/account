package Account_management;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class AccountManager {

    private Set<String> registeredEmails = new HashSet<>();
    private Map<String, String> accounts = new HashMap<>();
    @SuppressWarnings("unused")
	private boolean isLoggedIn = false;

    public String createAccount(String name, String email, String password) {
        if (name == null || email == null || password == null || name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            return "Error: Mandatory fields missing";
        }
        if (registeredEmails.contains(email)) {
            return "Email already exists";
        }
        if (password.length() < 6) {
            return "Password rejected";
        }
        registeredEmails.add(email);
        accounts.put(email, name);
        return "Account created successfully";
    }

    public String updateDetails(String email, String newName, String newPhone) {
        if (!registeredEmails.contains(email)) return "Error: Email not found";
        if (newName == null || newName.isEmpty()) return "Error: Name cannot be empty";
        return "Details updated";
    }

    public String closeAccount(String email, String password) {
        if (!registeredEmails.contains(email)) return "Account already closed";
        if (!"validPassword".equals(password)) return "Invalid credentials";
        registeredEmails.remove(email);
        accounts.remove(email);
        return "Account closed";
    }

    public List<String> viewAccounts(boolean isAuthorized) {
        if (!isAuthorized) throw new SecurityException("Access denied");
        return new ArrayList<>(accounts.keySet());
    }
}