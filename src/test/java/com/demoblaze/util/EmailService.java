package com.demoblaze.util;

import java.io.File;
import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;
import javax.activation.*;

public class EmailService {

  
    private static void sendEmail(String recipientEmail, String subject, String bodyText, File attachment) {
 
        String host = "smtp.gmail.com";
        String senderEmail = "1982jayamala@gmail.com";
        String senderPassword = "edzx tkdz bnxi xdmg"; 

       
        Properties properties = new Properties();
        properties.put("mail.smtp.host", host);
        properties.put("mail.smtp.port", "587");
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");

       
        Session session = Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(senderEmail, senderPassword);
            }
        });

        try {
           
            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress(senderEmail));
            message.addRecipient(Message.RecipientType.TO, new InternetAddress(recipientEmail));
            message.setSubject(subject);

           
            MimeBodyPart textBodyPart = new MimeBodyPart();
            textBodyPart.setText(bodyText);

          
            Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(textBodyPart);

            if (attachment != null && attachment.exists()) {
                MimeBodyPart attachmentBodyPart = new MimeBodyPart();
                DataSource source = new FileDataSource(attachment);
                attachmentBodyPart.setDataHandler(new DataHandler(source));
                attachmentBodyPart.setFileName(attachment.getName());
                multipart.addBodyPart(attachmentBodyPart);
            }

            
            message.setContent(multipart);

           
            Transport.send(message);
            System.out.println(subject + " email sent successfully to " + recipientEmail);

        } catch (MessagingException e) {
            e.printStackTrace();
            System.out.println("Failed to send " + subject + " email.");
        }
    }

 
   
    
    public static void sendConfirmationEmail(String recipientEmail) {
        String subject = "Email Confirmation";
        String bodyText = "Thank you for contacting us. Please click the link below to confirm your email address.\n" +
                          "http://demoblaze.com/" + recipientEmail;
        sendEmail(recipientEmail, subject, bodyText, null);
    }

    
    
    
    
    
    public static void sendOrderConfirmationEmail(String userEmail, String screenshotPath) {
        File screenshot = new File(screenshotPath);

       
        if (!screenshot.exists()) {
            System.out.println("Screenshot not found. Email not sent.");
            return; 
        }

        String subject = "Order Confirmation";
        String bodyText = "Dear User,\n\nYour order has been confirmed successfully. Please find the screenshot attached.";
        sendEmail(userEmail, subject, bodyText, screenshot); 
    }

}
