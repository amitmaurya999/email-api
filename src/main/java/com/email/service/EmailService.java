package com.email.service;

import org.springframework.stereotype.Service;

import java.util.Properties;
import jakarta.mail.*;
import jakarta.mail.internet.*;

@Service
public class EmailService {

    public boolean sendEmail(String subject, String message, String to) {

        boolean flag = false;

        String from = "your-email@gmail.com";

        // variable for gmail
        String host = "smtp.gmail.com";

        // get system properties
        Properties properties = System.getProperties();

        System.out.println("PROPERTIES " + properties);

        // setting important info to properties object
        properties.put("mail.smtp.host", host);
        properties.put("mail.smtp.port", "465");
        properties.put("mail.smtp.ssl.enable", "true");
        properties.put("mail.smtp.auth", "true");

        // step 1: get session object
        Session session = Session.getInstance(properties, new Authenticator() {

            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication("your-email@gmail.com", "your-app-password");
            }

        });

        session.setDebug(true);

        // step 2: compose message
        MimeMessage m = new MimeMessage(session);

        try {

            // from email
            m.setFrom(new InternetAddress(from));

            // adding recipient
            m.addRecipient(Message.RecipientType.TO, new InternetAddress(to));

            // adding subject
            m.setSubject(subject);

            // adding text to message
            m.setText(message);

            // step 3: send message
            Transport.send(m);

            System.out.println("Sent success...");
            flag = true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return flag;
    }
}