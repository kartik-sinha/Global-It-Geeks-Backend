package com.example.Global_ITGeeks.Payment.Controller;



import com.example.Global_ITGeeks.Payment.dto.CreateOrderRequest;
import com.example.Global_ITGeeks.Payment.dto.VerifyPaymentRequest;
import com.example.Global_ITGeeks.Payment.Service.PaymentService;
import com.razorpay.Order;
import com.razorpay.RazorpayException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/create-order")
    public ResponseEntity<?> createOrder(@RequestBody CreateOrderRequest request)
            throws RazorpayException {

        Order order = paymentService.createOrder(request.getAmount());
        return ResponseEntity.ok(order.toString());
    }

    @PostMapping("/verify")
    public ResponseEntity<?> verifyPayment(@RequestBody VerifyPaymentRequest request)
            throws RazorpayException {

        boolean isValid = paymentService.verifySignature(
                request.getRazorpayOrderId(),
                request.getRazorpayPaymentId(),
                request.getRazorpaySignature()
        );

        if (isValid) {
            return ResponseEntity.ok("Payment verified successfully");
        } else {
            return ResponseEntity.badRequest().body("Invalid payment signature");
        }
    }
}
