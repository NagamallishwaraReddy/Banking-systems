package com.banking.paymentservice.service;

import com.banking.paymentservice.dto.CreatePaymentRequest;
import com.banking.paymentservice.dto.PaymentOrderResponse;
import com.banking.paymentservice.repository.PaymentRepository;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import netscape.javascript.JSObject;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class PaymentService {
    private final PaymentRepository paymentRepository;
    @Value("${razorpay-key-id}")
    private  String keyId;
    @Value("${razorpay-key-secret}")
    private String KeySecret;

    private static final String PAYMENT_COMPLETED_TOPIC="payment.completed";
    private static final String PAYMENT_FAILED_TOPIC="payment.completed";
//    Create Razorpay payment order
//     1.Create order in Razorpay
//     2.Save Payment record in DB
//      3. Return order details to frontend
//      4.Frontened shows Razorpay checkout
//       5.User pays
//       6.Razorpay calls webhook

   public PaymentOrderResponse createPaymentOrder(CreatePaymentRequest request) throws RazorpayException {
     log.info("Creating payment order for account :{}  amount :{}",request.getAccountNumber(),request.getAmount());
       RazorpayClient razorpayClient=new RazorpayClient(keyId,KeySecret);
       //Converted Amount
       int convertedAmount=request.getAmount().multiply(BigDecimal.valueOf(100)).intValue();
       JSONObject orderRequest=new JSONObject();
       orderRequest.put("amount",convertedAmount);
       orderRequest.put("currency","USD/INR");
       orderRequest.put("receipt","rcpt_"+ System.currentTimeMillis() + UUID.randomUUID().toString().replace("-","").substring(0,10));



   }

}
