package com.coinmarket.app;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.UUID;

public class PurchaseManager {

    public static final String PENDING = "PENDING_PAYMENT";
    public static final String PAID = "PAID";
    public static final String PROCESSING = "PROCESSING";
    public static final String COMPLETED = "COMPLETED";
    public static final String FAILED = "FAILED";

    private final SharedPreferences prefs;

    public PurchaseManager(Context context) {
        prefs = context.getSharedPreferences(
            "coinmarket", Context.MODE_PRIVATE
        );
    }

    public synchronized String createOrder(
        String product,
        String username,
        int quantity,
        String payment
    ) {
        try {
            if(product == null || username == null || payment == null)
                return null;

            product = product.trim();
            username = username.trim().replace("@", "");
            payment = payment.trim();

            if(product.isEmpty() || username.isEmpty())
                return null;

            if(!username.matches("[a-zA-Z0-9_]{5,32}"))
                return null;

            if(quantity < 1 || quantity > 1000000)
                return null;

            if(!payment.equals("Alif") &&
               !payment.equals("Dushanbe City"))
                return null;

            JSONArray orders = getOrders();

            String id = UUID.randomUUID().toString();

            JSONObject order = new JSONObject();
            order.put("id", id);
            order.put("product", product);
            order.put("username", username);
            order.put("quantity", quantity);
            order.put("payment", payment);
            order.put("status", PENDING);
            order.put("credited", false);
            order.put("created", System.currentTimeMillis());

            orders.put(order);

            boolean saved = prefs.edit()
                .putString("purchase_orders", orders.toString())
                .commit();

            return saved ? id : null;

        } catch(Exception e) {
            return null;
        }
    }

    public synchronized JSONArray getOrders() {
        try {
            return new JSONArray(
                prefs.getString("purchase_orders", "[]")
            );
        } catch(Exception e) {
            return new JSONArray();
        }
    }

    public JSONObject getOrder(String id) {
        if(id == null) return null;

        JSONArray orders = getOrders();

        for(int i = 0; i < orders.length(); i++) {
            JSONObject order = orders.optJSONObject(i);

            if(order != null &&
               id.equals(order.optString("id"))) {
                return order;
            }
        }

        return null;
    }

    public int getOrderCount() {
        return getOrders().length();
    }
}
