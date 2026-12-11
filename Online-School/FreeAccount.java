public class FreeAccount extends Account {
    public FreeAccount(String login, String code) {
        super(login, code);
    }
    @Override
    public int getDailyLimit() {
        return 2;
    }
    @Override
    public int getMonthlyPrice() {
        return 0;
    }
}