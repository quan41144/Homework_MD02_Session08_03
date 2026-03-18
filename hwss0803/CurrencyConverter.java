package hwss0803;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

public class CurrencyConverter {
    private static double rate = 26310;
    public static void setRate(double rate) {
        if (rate < 25000) {
            System.out.println("Tỷ lệ USD và VND không đúng!");
            return;
        }
        CurrencyConverter.rate = rate;
        System.out.println("Tỷ giá hiện hành: " + rate + " VND");
    }
    public static double getRate() {
        return rate;
    }
    public static double toUSD(int vnd) {
        return formatUSD(vnd/getRate());
    }
    public static double formatUSD(double usd) {
        BigDecimal bd = new BigDecimal(usd);
        bd = bd.setScale(2, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }
}
