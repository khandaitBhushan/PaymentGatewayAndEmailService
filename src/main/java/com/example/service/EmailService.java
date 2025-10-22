package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendMail(String toMail,String name,String course,double amount){
        SimpleMailMessage messageWriter = new SimpleMailMessage();
        messageWriter.setTo(toMail);
        messageWriter.setSubject("Payment successfull for "+course+" worth : "+amount);
        messageWriter.setText("Hi "+name+",\n\n"+
                "Thank you for enrolling in this "+" course. \n\n"+
                "We are looking to see you in class ");
        mailSender.send(messageWriter);
    }
}
