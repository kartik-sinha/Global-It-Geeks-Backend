package com.example.Global_ITGeeks.Payment.Service;

import com.razorpay.*;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    @Value("${razorpay.key.id}")
    private String keyId;

    @Value("${razorpay.key.secret}")
    private String keySecret;

    public Order createOrder(int amount) throws RazorpayException {
        RazorpayClient client = new RazorpayClient(keyId, keySecret);

        JSONObject options = new JSONObject();
        options.put("amount", amount * 100); // ₹ → paise
        options.put("currency", "INR");
        options.put("receipt", "order_rcpt_" + System.currentTimeMillis());

        return client.orders.create(options);
    }

    public boolean verifySignature(String orderId, String paymentId, String signature)
            throws RazorpayException {

        String payload = orderId + "|" + paymentId;
        return Utils.verifySignature(payload, signature, keySecret);
    }
}
