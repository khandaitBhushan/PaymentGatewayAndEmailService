package com.example.service;

import com.example.entity.PaymentOrder;
import com.example.repo.PaymentRepo;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PaymentService {

    @Value("${razorpay.key-id}")
    private String keyId;

    @Value("${razorpay.key-secret}")
    private String secret;

    @Autowired
    private PaymentRepo paymentRepo;

    @Autowired
    private EmailService emailService;


    public String createOder(PaymentOrder orderDatails) throws RazorpayException {
        System.out.println("Inside service.......");
        RazorpayClient client = new RazorpayClient(keyId,secret);
        JSONObject orderRequest = new JSONObject();
        orderRequest.put("amount",orderDatails.getAmount()*100);
        orderRequest.put("currency","INR");
        orderRequest.put("receipt","txn_"+ UUID.randomUUID());

        Order razorpayOrder = client.orders.create(orderRequest);
        System.out.println(razorpayOrder.toJson());
        System.out.println(razorpayOrder.toString());

        orderDatails.setOrderId(razorpayOrder.get("id"));
        orderDatails.setStatus("CREATED");
        orderDatails.setCreatedAt(LocalDateTime.now());

        System.out.println("All service done.....");
        paymentRepo.save(orderDatails);

        System.out.println("Returning from service.....");
        return razorpayOrder.toString();
    }

    public void updateOrderStatus(String paymentId, String orderId, String status) {
        PaymentOrder order = paymentRepo.findByOrderId(orderId);
        order.setPaymentId(paymentId);
        order.setStatus(status);
        paymentRepo.save(order);
        if(order.getStatus().equalsIgnoreCase("CAPTURED") || order.getStatus().equalsIgnoreCase("PAID")){
            emailService.sendMail(order.getEmail(),
                    order.getName(),
                    order.getCourseName(),
                    order.getAmount());
            System.out.println("Mail sent successfully...");
        }
        else System.out.println("No user found....");
    }
}
