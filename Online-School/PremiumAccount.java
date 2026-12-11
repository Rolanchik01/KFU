import java.util.*;
public class PremiumAccount extends Account implements PromoApplicable{
    private boolean promoApplied;
    public PremiumAccount(String login, String code) {
        super(login, code);
        this.promoApplied = false;
    }
    @Override
    public int getDailyLimit() {
        return 10;
    }
    @Override
    public  int getMonthlyPrice() {
        if (promoApplied) {
            return 480;
        } return 600;
    }
    @Override
    public boolean applyPromo(String promo) {
        if (getStatus() == AccountStatus.ACTIVE && !promoApplied && promo != null) {
            if (promo.matches("EDU-[0-9]{4}")) {
                this.promoApplied = true;
                return true;
            }
        } return false;
    }
}