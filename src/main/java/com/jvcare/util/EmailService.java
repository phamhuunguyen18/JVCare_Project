package com.jvcare.util;

import javax.mail.*;
import javax.mail.internet.*;
import java.util.Properties;
import io.github.cdimascio.dotenv.Dotenv;

public class EmailService {
    
    private static final Dotenv dotenv = Dotenv.load();
    private static final String SMTP_HOST = dotenv.get("SMTP_HOST", "smtp.gmail.com");
    private static final String SMTP_PORT = dotenv.get("SMTP_PORT", "587");
    private static final String SMTP_USER = dotenv.get("SMTP_USER");
    private static final String SMTP_PASSWORD = dotenv.get("SMTP_PASSWORD");
    
    /**
     * Gửi email xác nhận lịch hẹn (HTML Template)
     */
    public static boolean sendAppointmentConfirmation(String toEmail, String patientName, 
            String appointmentDate, String appointmentTime, String doctorName) {
        
        String subject = "Xác nhận lịch hẹn thành công - JVCare";
        String body = "<!DOCTYPE html><html><head><meta charset='UTF-8'></head><body>" +
               "<div style='font-family: Arial, sans-serif; max-width: 600px; margin: 0 auto; border: 1px solid #e0e0e0; border-radius: 8px; overflow: hidden;'>" +
               "<div style='background-color: #2c3e50; color: white; padding: 20px; text-align: center;'>" +
               "<h2>XÁC NHẬN LỊCH HẸN KHÁM BỆNH</h2></div>" +
               "<div style='padding: 20px; color: #333333; line-height: 1.6;'>" +
               "<p>Kính gửi quý bệnh nhân <strong>" + patientName + "</strong>,</p>" +
               "<p>Hệ thống y tế <strong>JVCare</strong> xin thông báo lịch hẹn khám của bạn đã được xác nhận thành công với thông tin chi tiết sau:</p>" +
               "<div style='background: #f8f9fa; padding: 15px; border-radius: 5px; border-left: 4px solid #2c3e50; margin: 20px 0;'>" +
               "<p style='margin: 5px 0;'><strong>Ngày khám:</strong> " + appointmentDate + "</p>" +
               "<p style='margin: 5px 0;'><strong>Giờ khám:</strong> " + appointmentTime + "</p>" +
               "<p style='margin: 5px 0;'><strong>Bác sĩ phụ trách:</strong> " + doctorName + "</p></div>" +
               "<p>Vui lòng đến trước giờ hẹn 15 phút để hoàn tất thủ tục y tế. Xin cảm ơn!</p></div>" +
               "<div style='background-color: #f1f1f1; padding: 10px; text-align: center; font-size: 12px; color: #7f8c8d;'>" +
               "JVCare - Hệ thống Quản lý Bệnh án Điện tử thông minh</div></div></body></html>";
        
        return sendEmail(toEmail, subject, body);
    }
    
    /**
     * Gửi email thông báo hủy lịch hẹn
     */
    public static boolean sendAppointmentCancellation(String toEmail, String patientName, 
            String appointmentDate, String appointmentTime) {
        
        String subject = "Thông báo hủy lịch hẹn - JVCare";
        String body = "<!DOCTYPE html><html><head><meta charset='UTF-8'></head><body>" +
               "<div style='font-family: Arial, sans-serif; max-width: 600px; margin: 0 auto; border: 1px solid #f8d7da; border-radius: 8px; overflow: hidden;'>" +
               "<div style='background-color: #dc3545; color: white; padding: 20px; text-align: center;'>" +
               "<h2>THÔNG BÁO HỦY LỊCH HẸN</h2></div>" +
               "<div style='padding: 20px; color: #333333; line-height: 1.6;'>" +
               "<p>Kính gửi anh/chị <strong>" + patientName + "</strong>,</p>" +
               "<p>Lịch hẹn khám bệnh của bạn vào lúc <strong>" + appointmentTime + "</strong> ngày <strong>" + appointmentDate + "</strong> đã bị hủy trên hệ thống.</p>" +
               "<p>Nếu đây là một sự nhầm lẫn hoặc bạn muốn đặt lại lịch hẹn mới, vui lòng truy cập lại vào hệ thống JVCare hoặc liên hệ hotline chăm sóc khách hàng của chúng tôi.</p>" +
               "<p>Xin chân thành cảm ơn vì sự bất tiện này.</p></div>" +
               "<div style='background-color: #f1f1f1; padding: 10px; text-align: center; font-size: 12px; color: #7f8c8d;'>" +
               "JVCare - Hệ thống Quản lý Bệnh án Điện tử thông minh</div></div></body></html>";
        
        return sendEmail(toEmail, subject, body);
    }
    
    private static boolean sendEmail(String toEmail, String subject, String body) {
        if (SMTP_USER == null || SMTP_PASSWORD == null) {
            System.err.println("LỖI: Chưa cấu hình SMTP_USER hoặc SMTP_PASSWORD trong file .env!");
            return false;
        }
        
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", SMTP_HOST);
        props.put("mail.smtp.port", SMTP_PORT);
        
        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(SMTP_USER, SMTP_PASSWORD);
            }
        });
        
        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(SMTP_USER, "Hệ thống JVCare"));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
            message.setSubject(subject);
            message.setContent(body, "text/html; charset=utf-8");
            
            Transport.send(message);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}