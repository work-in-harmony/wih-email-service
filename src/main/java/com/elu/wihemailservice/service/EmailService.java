package com.elu.wihemailservice.service;

import jakarta.mail.internet.MimeMessage;
import lombok.AllArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class EmailService {

    private JavaMailSender mailSender;


    public void sentOtpEmail(String email, String otp) {
        try {
            System.out.println("Sending email to " + email);
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);
            helper.setTo(email);
            helper.setSubject("Your verification code");
            helper.setText(buildHtmlTemplate(otp), true);
            mailSender.send(mimeMessage);
        } catch (Exception e) {
            throw new RuntimeException("Failed to sent mail", e);
        }
    }

    private static String buildHtmlTemplate(String otp) {

        String html = """
                <!DOCTYPE html>
                <html>
                <head>
                  <meta charset="UTF-8">
                  <meta name="viewport" content="width=device-width, initial-scale=1.0">
                </head>
                <body style="margin:0; padding:0; font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Arial, sans-serif; background-color:#181818;">
                  <table width="100%" cellpadding="0" cellspacing="0" style="background-color:#181818; padding:40px 20px;">
                    <tr>
                      <td align="center">
                        <table width="600" cellpadding="0" cellspacing="0" style="max-width:600px; background-color:#212121; border-radius:12px; overflow:hidden; box-shadow: 0 4px 6px rgba(0,0,0,0.3);">
                
                          <!-- Header Section -->
                          <tr>
                            <td style="background: linear-gradient(135deg, #353535 0%, #212121 100%); padding:40px 40px 30px 40px; text-align:center;">
                              <div style="width:60px; height:60px; background-color:#424242; border-radius:50%; margin:0 auto 20px; display:inline-flex; align-items:center; justify-content:center;">
                                <svg width="30" height="30" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                                  <path d="M12 2C6.48 2 2 6.48 2 12C2 17.52 6.48 22 12 22C17.52 22 22 17.52 22 12C22 6.48 17.52 2 12 2ZM10 17L5 12L6.41 10.59L10 14.17L17.59 6.58L19 8L10 17Z" fill="#ececec"/>
                                </svg>
                              </div>
                              <h1 style="margin:0; font-size:28px; font-weight:700; color:#ececec; letter-spacing:-0.5px;">Verify Your Email</h1>
                            </td>
                          </tr>
                
                          <!-- Content Section -->
                          <tr>
                            <td style="padding:40px 40px 30px 40px;">
                              <p style="margin:0 0 24px 0; font-size:16px; line-height:1.6; color:#ececec;">
                                Thank you for signing up! Please use the verification code below to confirm your email address.
                              </p>
                
                              <!-- Verification Code Box -->
                              <div style="background: linear-gradient(135deg, #353535 0%, #424242 100%); border-radius:10px; padding:30px; text-align:center; margin:30px 0; border:2px solid #424242;">
                                <p style="margin:0 0 10px 0; font-size:13px; color:#ececec; text-transform:uppercase; letter-spacing:1.5px; font-weight:600;">Your Verification Code</p>
                                <div style="font-size:42px; font-weight:800; letter-spacing:8px; color:#ececec; font-family: 'Courier New', monospace; margin:15px 0;">
                                  {{OTP}}
                                </div>
                                <p style="margin:10px 0 0 0; font-size:13px; color:#ececec; opacity:0.7;">
                                  <svg style="vertical-align:middle; margin-right:6px;" width="16" height="16" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                                    <path d="M12 2C6.5 2 2 6.5 2 12S6.5 22 12 22 22 17.5 22 12 17.5 2 12 2ZM12 20C7.59 20 4 16.41 4 12S7.59 4 12 4 20 7.59 20 12 16.41 20 12 20ZM12.5 7H11V13L16.2 16.2L17 14.9L12.5 12.2V7Z" fill="#ececec" opacity="0.7"/>
                                  </svg>
                                  Expires in 5 minutes
                                </p>
                              </div>
                
                              <p style="margin:24px 0 0 0; font-size:15px; line-height:1.6; color:#ececec;">
                                Enter this code in the verification form to complete your registration.
                              </p>
                            </td>
                          </tr>
                
                          <!-- Footer Section -->
                          <tr>
                            <td style="background-color:#181818; padding:30px 40px; border-top:1px solid #353535;">
                              <p style="margin:0 0 8px 0; font-size:13px; color:#ececec; opacity:0.6; line-height:1.5;">
                                If you didn't request this verification code, you can safely ignore this email. The code will expire automatically.
                              </p>
                              <p style="margin:0; font-size:12px; color:#ececec; opacity:0.5;">
                                © 2025 WorkInHarmony. All rights reserved.
                              </p>
                            </td>
                          </tr>
                
                        </table>
                      </td>
                    </tr>
                  </table>
                </body>
                </html>
                """;

        return html.replace("{{OTP}}", otp);
    }

}
