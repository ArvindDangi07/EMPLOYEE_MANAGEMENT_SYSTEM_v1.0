package com.ownJWT.service;

import org.springframework.beans.factory.annotation.Autowired;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendResetEmail(String toEmail, String resetLink) throws MessagingException {

        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);

        String htmlContent =
                "<!DOCTYPE html>" +
                        "<html>" +
                        "<body style='margin:0; padding:0; background-color:#f4f6f8; font-family:Arial, sans-serif;'>" +

                        "<table width='100%' cellpadding='0' cellspacing='0'>" +
                        "<tr>" +
                        "<td align='center'>" +

                        "<table width='600' cellpadding='0' cellspacing='0' style='background:#ffffff; margin-top:40px; border-radius:8px; overflow:hidden; box-shadow:0 4px 10px rgba(0,0,0,0.05);'>" +

                        // Header

                        "<tr>" +
                        "<td style='background:#2563eb; padding:20px; text-align:center; color:#ffffff;'>" +
                        "<h2 style='margin:0;'>Password Reset Request</h2>" +
                        "</td>" +
                        "</tr>" +

                        // Body
                        "<tr>" +
                        "<td style='padding:30px; color:#333333;'>" +

                        "<p style='font-size:16px;'>Hello,</p>" +

                        "<p style='font-size:15px; line-height:1.6;'>We received a request to reset your password. Click the button below to reset it. This link will expire in <strong>15 minutes</strong>.</p>" +

                        "<div style='text-align:center; margin:30px 0;'>" +
                        "<a href='" + resetLink + "' " +
                        "style='background:#2563eb; color:#ffffff; padding:12px 25px; text-decoration:none; border-radius:5px; font-size:15px; font-weight:bold;'>Reset Password</a>" +
                        "</div>" +

                        "<p style='font-size:14px; color:#666;'>If you did not request a password reset, please ignore this email.</p>" +

                        "<p style='font-size:14px; color:#666;'>Thanks,<br/>Your Support Team</p>" +

                        "</td>" +
                        "</tr>" +

                        // Footer
                        "<tr>" +
                        "<td style='background:#f4f6f8; padding:15px; text-align:center; font-size:12px; color:#888;'>" +
                        "© 2024 Your Company. All rights reserved." +
                        "</td>" +
                        "</tr>" +

                        "</table>" +

                        "</td>" +
                        "</tr>" +
                        "</table>" +

                        "</body>" +
                        "</html>";

        helper.setTo(toEmail);
        helper.setSubject("Reset Your Password");
        helper.setText(htmlContent, true); // true = HTML

        mailSender.send(message);
    }
}