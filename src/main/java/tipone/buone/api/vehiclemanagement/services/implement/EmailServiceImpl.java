package tipone.buone.api.vehiclemanagement.services.implement;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import tipone.buone.api.vehiclemanagement.common.constants.MessageConstant;
import tipone.buone.api.vehiclemanagement.enums.ErrorCode;
import tipone.buone.api.vehiclemanagement.exceptions.AppException;
import tipone.buone.api.vehiclemanagement.services.EmailService;
import tipone.buone.api.vehiclemanagement.services.OtpService;

@RequiredArgsConstructor
@Service
public class EmailServiceImpl implements EmailService {
    private final JavaMailSender javaMailSender;
    private final OtpService otpService;
    @Value("${USERNAME_GOOGLE}")
    private String fromEmail;
    @Override
    public void sendOtpByEmail(String email) {
        String otp = otpService.generateOtp(email);
        try{
            MimeMessage message = javaMailSender.createMimeMessage();
            MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(message, true,"UTF-8");
            mimeMessageHelper.setFrom(fromEmail);
            mimeMessageHelper.setTo(email);
            mimeMessageHelper.setSubject(MessageConstant.TITLE_SUBJECT_EMAIL);
            String htmlContent = """
            <html>
            <body style="font-family: Arial, sans-serif; background-color: #f4f4f4; padding: 20px;">
              <table width="100%%" style="max-width: 600px; margin: auto; background-color: #ffffff; border-radius: 8px; box-shadow: 0 0 10px rgba(0,0,0,0.1);">
                <tr>
                  <td style="padding: 30px; text-align: center;">
                    <h2 style="color: #333;">Verify Your Email Address</h2>
                    <p style="font-size: 16px; color: #555;">Hello,</p>
                    <p style="font-size: 16px; color: #555;">Here is your OTP code to verify your account:</p>
                    <div style="margin: 20px 0;">
                      <span style="display: inline-block; font-size: 28px; letter-spacing: 5px; font-weight: bold; color: #FF8900;">%s</span>
                    </div>
                    <p style="font-size: 14px; color: #888;">This OTP will expire in 10 minutes. Please do not share it with anyone.</p>
                    <p style="margin-top: 30px; font-size: 14px; color: #999;">Sincerely,<br>For any inquiries, please contact: Intern_Batch19</p>
                  </td>
                </tr>
              </table>
            </body>
            </html>
            """.formatted(otp);
            mimeMessageHelper.setText(htmlContent, true);
            javaMailSender.send(message );
        } catch (MessagingException e) {
            throw new AppException(ErrorCode.MAIL_SEND_FAILED);
        }
    }
}