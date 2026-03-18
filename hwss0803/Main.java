package hwss0803;

import static hwss0803.CurrencyConverter.toUSD;

public class Main {
    public static void main(String[] args) {
        System.out.println("VND: " + CurrencyConverter.formatUSD(toUSD(11252348)) + " USD");
    }
}
