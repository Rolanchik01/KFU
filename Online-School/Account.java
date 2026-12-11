import java.util.*;
public abstract class Account {
    private String login;
    private String code;
    private AccountStatus status;
    private int failedAttempts;
    private int usedLessons;
    private static final int MAX_ATTEMPTS = 3;

    public Account(String login, String code) {
        this.login = login;
        this.code = code;
        this.status = AccountStatus.ACTIVE;
        this.failedAttempts = 0;
        this.usedLessons = 0;
    }

    public String getLogin() {
        return login;
    }
    public AccountStatus getStatus() {
        return status;
    }
    public int getFailedAttempts() {
        return failedAttempts;
    }
    public int getUsedLessons() {
        return usedLessons;
    }
    public static boolean isValidLogin(String login) {
        if (login == null) {
            return false;
        } return login.matches("[a-zA-Z][a-zA-Z0-9]{3,7}");
    }
    public static boolean isValidCode(String code) {
        if (code == null) {
            return false;
        } return code.matches("[0-9]{4}");
    }
    public boolean authenticate(String input) {
        if (this.status == AccountStatus.BLOCKED) {
            return false;
        }
        else if (input != null && input.equals(this.code)) {
            this.failedAttempts = 0;
            return true;
        } this.failedAttempts++;
        if (this.failedAttempts >= MAX_ATTEMPTS) {
            this.status = AccountStatus.BLOCKED;
        }
        return false;
    }
    public abstract int getDailyLimit();
    public abstract int getMonthlyPrice();
    public boolean useLesson(int count) {
        if (this.status == AccountStatus.ACTIVE && count>0 && (this.usedLessons + count) <= getDailyLimit()) {
            this.usedLessons += count;
            return true;
        } return false;
    }
    public boolean useLesson() {
        return useLesson(1);
    }
}