package service;

import entity.WasteReport;

public class MailUtil {
    
    // Send notification email to admin
    public static void sendReportNotification(WasteReport report) {
        // In a real project, you would use JavaMail API here
        // For now, we'll just log it to console
        System.out.println("========================================");
        System.out.println("EMAIL NOTIFICATION");
        System.out.println("To: admin@municipality.org");
        System.out.println("Subject: New Waste Report Submitted");
        System.out.println("Report ID: " + report.getReportId());
        System.out.println("Title: " + report.getTitle());
        System.out.println("Location: " + report.getAddress());
        System.out.println("Status: " + report.getStatus());
        System.out.println("========================================");
        
        // TODO: Implement actual email sending using JavaMail
        /*
        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        
        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication("your-email@gmail.com", "your-password");
            }
        });
        
        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress("noreply@wastemanagement.com"));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse("admin@municipality.org"));
            message.setSubject("New Waste Report Submitted");
            message.setText("Report ID: " + report.getReportId() + "\n" +
                           "Title: " + report.getTitle() + "\n" +
                           "Location: " + report.getAddress());
            Transport.send(message);
        } catch (MessagingException e) {
            e.printStackTrace();
        }
        */
    }
}