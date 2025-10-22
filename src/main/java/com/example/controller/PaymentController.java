package com.example.controller;

import com.example.entity.PaymentOrder;
import com.example.service.PaymentService;
import com.razorpay.RazorpayException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/create-order")
    public ResponseEntity<String> createOrder(@RequestBody PaymentOrder order){
        try{
            System.out.println("inside controller.....");
            String response = paymentService.createOder(order);
            return ResponseEntity.ok(response);
        }catch (RazorpayException e){
            System.out.println(e.getMessage());
            return  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error Creating order....");
        }
    }


    @PostMapping("/update-order")
    public ResponseEntity<String>updateOrderStatus(@RequestParam String paymentId,
                                                   @RequestParam String orderId,
                                                   @RequestParam String status){
        paymentService.updateOrderStatus(paymentId,orderId,status);
        System.out.println("Order placed successfully.....");
        return ResponseEntity.ok("Order Updated Successfully....");
    }
}
