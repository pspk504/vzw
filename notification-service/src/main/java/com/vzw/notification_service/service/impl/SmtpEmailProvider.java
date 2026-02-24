package com.vzw.notification_service.service.impl;

import com.vzw.notification_service.service.EmailProvider;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Value;

import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class SmtpEmailProvider implements EmailProvider {

    private final JavaMailSender mailSender;

    @Value("${notification.mail.from}")
    private String from;

    public SmtpEmailProvider(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public void send(String to, String subject, String body) {

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper =
                    new MimeMessageHelper(message, true, "UTF-8");

            helper.setFrom(from);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(buildHtml(body), true);

            mailSender.send(message);

        } catch (Exception e) {
            throw new RuntimeException("Email failed: " + e.getMessage());
        }
    }

    private String buildHtml(String body) {
        return """
            <html>
            <body style="font-family:Arial">
                <h2>VZW E-Commerce</h2>
                <p>%s</p>
                <hr/>
                <small>Do not reply to this email.</small>
            </body>
            </html>
            """.formatted(body);
    }
}

