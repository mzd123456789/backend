package com.agrofores.paltform.common.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${app.mail.from}")
    private String from;

    @Value("${app.mail.name}")
    private String appName;

    public void sendOtpEmail(String to, String otp) {

        try {
            MimeMessage message = mailSender.createMimeMessage();

            MimeMessageHelper helper =
                    new MimeMessageHelper(message, true, "UTF-8");

            helper.setFrom(from, appName);
            helper.setTo(to);
            helper.setSubject("Your Login Verification Code");

            String html = """
                <!DOCTYPE html>
                <html>
                <body style="font-family: Arial, sans-serif;
                             background-color: #f4f4f4;
                             padding: 30px;">

                    <div style="max-width: 500px;
                                margin: auto;
                                background: white;
                                padding: 30px;
                                border-radius: 12px;">

                        <h2 style="color: #2563eb;">
                            Email Verification
                        </h2>

                        <p>
                            Use the following code to complete
                            your login:
                        </p>

                        <div style="background: #f1f5f9;
                                    padding: 20px;
                                    text-align: center;
                                    border-radius: 8px;">

                            <h1 style="letter-spacing: 10px;
                                       color: #2563eb;">
                                %s
                            </h1>

                        </div>

                        <p>
                            This code expires in 5 minutes.
                        </p>

                        <p style="color: #64748b;">
                            If you did not request this code,
                            you can ignore this email.
                        </p>

                        <hr>

                        <small>
                            © 2026 Agrofores. All rights reserved.
                        </small>

                    </div>
                </body>
                </html>
                """.formatted(otp);

            helper.setText(html, true);

            mailSender.send(message);

        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to send OTP email", e
            );
        }
    }
}

