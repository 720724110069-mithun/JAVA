class AppConfig {
    static final String appName;
    static final String version;
    static final int maxUserSessions;

    static {
        appName = "University Portal";
        version = "2.0";
        maxUserSessions = 100;
    }

    static void displayConfig() {
        System.out.println("Application Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum User Sessions: " + maxUserSessions);
    }

    static boolean supportsVersion(String requestedVersion) {
        return version.equals(requestedVersion);
    }
}

public class Q4_ApplicationConfiguration {
    public static void main(String[] args) {
        AppConfig.displayConfig();

        String requestedVersion = "2.0";

        if (AppConfig.supportsVersion(requestedVersion)) {
            System.out.println("Version is supported");
        } else {
            System.out.println("Version is not supported");
        }
    }
}
