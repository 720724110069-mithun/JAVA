class User {
    String username;
    int loginAttempts;
    boolean locked;
    static final int MAX_ATTEMPTS;
    static boolean policyLoaded;

    static {
        MAX_ATTEMPTS = 3;
        policyLoaded = true;
        System.out.println("Security Policy Loaded");
    }

    User(String username) {
        this.username = username;
        loginAttempts = 0;
        locked = false;
    }

    void login(boolean correctPassword) {
        if (!policyLoaded) {
            System.out.println("Security policy is not loaded");
            return;
        }

        if (locked) {
            System.out.println(username + " account is locked");
            return;
        }

        if (correctPassword) {
            System.out.println(username + " login successful");
            loginAttempts = 0;
        } else {
            loginAttempts++;
            System.out.println(username + " incorrect password. Attempts: " + loginAttempts);

            if (loginAttempts >= MAX_ATTEMPTS) {
                locked = true;
                System.out.println(username + " account locked");
            }
        }
    }

    static boolean eligibleForLogin(User user) {
        return !user.locked && user.loginAttempts < MAX_ATTEMPTS;
    }
}

public class Q9_LoginSecurityManagement {
    public static void main(String[] args) {
        User u1 = new User("Arun");
        User u2 = new User("Bala");
        User u3 = new User("Charan");

        u1.login(true);

        u2.login(false);
        u2.login(false);

        u3.login(false);
        u3.login(false);
        u3.login(false);

        System.out.println("Arun eligible: " + User.eligibleForLogin(u1));
        System.out.println("Bala eligible: " + User.eligibleForLogin(u2));
        System.out.println("Charan eligible: " + User.eligibleForLogin(u3));
    }
}
