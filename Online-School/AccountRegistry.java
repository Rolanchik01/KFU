public class AccountRegistry {
    private Account[] accounts = new Account[20];
    private int count=0;

    public AccountRegistry() {

    }
    public boolean register(String login, String code, boolean premium) {
        if (Account.isValidLogin(login)==false) {
            return false;
        }
        if (Account.isValidCode(code)==false) {
            return false;
        }
        if (count >= accounts.length) {
            return false;
        }
        if (findByLogin(login)!=null) {
            return false;
        }
        if (premium) {
            accounts[count] = new PremiumAccount(login, code);
        } else {
            accounts[count] = new FreeAccount(login, code);
        }
        count++;
        return true;
    }
    public Account findByLogin(String login) {
        for (int i=0; i<count; i++) {
            if (accounts[i].getLogin().equals(login)) {
                return accounts[i];
            }
        } return null;
    }
    public int calculateMonthlyRevenue() {
        int total = 0;
        for (int i=0; i<count; i++) {
            if (accounts[i].getStatus() == AccountStatus.ACTIVE) {
                total += accounts[i].getMonthlyPrice();
            }
        } return total;
    }
    public int getCount() {
        return count;
    }
    public Account getAccount(int index) {
        if (index>=0  && index < count) {
            return accounts[index];
        } return null;
    }
}