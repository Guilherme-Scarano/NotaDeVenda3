package model;

import java.util.HashMap;
import java.util.Map;

public class DBMock {

    private final static Map<String, ProductData> products = new HashMap<>();
    private final static Map<String, Payment> payments = new HashMap<>();

    static {
        // descrição, preço, estoque
        products.put("pn", new ProductData("Pileco Nobre", 30, 35));
        products.put("fm", new ProductData("Feijão", 25, 30));
        products.put("ms", new ProductData("Macarrão Santa Amália", 8, 25));

        payments.put("cc", new CreditCard(5));
        payments.put("dc", new DebitCard(0));
        payments.put("pc", new Cash(5.0));
    }

    public static ProductData selectProduct(String code) {
        return products.get(code);
    }

    public static Payment selectPayment(String code) {
        return payments.get(code);
    }
}
