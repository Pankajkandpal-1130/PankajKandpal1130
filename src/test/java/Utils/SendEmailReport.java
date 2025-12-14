package Utils;

import java.util.List;
import java.util.Properties;
import jakarta.mail.*;
import jakarta.mail.internet.*;

public class SendEmailReport {

    public static void sendDetailedSummary(int total, int passed, int failed, int skipped,
                                           List<String> passedTests, List<String> failedTests, List<String> skippedTests) {
    	
    	String[] recipients = {
    			 "saurabh.saxena@makunaiglobal.ai",
				
				 "aditya.singh@makunaiglobal.ai",
				  
				  "jatin.sharma@makunaiglobal.ai",
				  "siddharth.tiwari@makunaiglobal.ai",
    		   
				 
				 
    		   
    		};
    	
     String from = "makunai.info@gmail.com";          
        final String appPassword = "kjtpteldgljxvezl";  
		
        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.ssl.trust", "smtp.gmail.com");

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(from, appPassword);
            }
        });

        try {
            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress(from));
            for (String to : recipients) {
                message.addRecipient(Message.RecipientType.TO, new InternetAddress(to));
            }
            message.setSubject("Automation Test Execution Report");

            StringBuilder body = new StringBuilder();
            body.append("<html><body style='font-family: Arial, sans-serif;'>");

            // Summary table
            body.append("<h2 style='color:#4B0082;'>Automation Test Execution Summary</h2>");
            body.append("<table border='1' cellpadding='8' cellspacing='0' style='border-collapse: collapse; text-align:center;'>");
            body.append("<tr style='background:#f2f2f2;'>")
                .append("<th>Total</th><th style='color:green;'>Passed</th><th style='color:red;'>Failed</th><th style='color:orange;'>Skipped</th>")
                .append("</tr>");
            body.append("<tr>")
                .append("<td>").append(total).append("</td>")
                .append("<td style='color:green; font-weight:bold;'>").append(passed).append("</td>")
                .append("<td style='color:red; font-weight:bold;'>").append(failed).append("</td>")
                .append("<td style='color:orange; font-weight:bold;'>").append(skipped).append("</td>")
                .append("</tr>");
            body.append("</table><br>");

			/*
			 * // ✅ Passed Test Cases Dropdown if (!passedTests.isEmpty()) {
			 * body.append("<details style='margin:10px 0;'>"); body.
			 * append("<summary style='color:green; font-size:15px; font-weight:bold; cursor:pointer;'>✅ Passed Test Cases ("
			 * ) .append(passedTests.size()).append(")</summary>");
			 * body.append("<ul style='margin-top:8px;'>"); for (String test : passedTests)
			 * { body.append("<li style='margin:5px 0; color:green;'>").append(test).append(
			 * "</li>"); } body.append("</ul>"); body.append("</details>"); }
			 */

            // ❌ Failed Test Cases Dropdown
            if (!failedTests.isEmpty()) {
                body.append("<details style='margin:10px 0;'>");
                body.append("<summary style='color:red; font-size:15px; font-weight:bold; cursor:pointer;'>❌ Failed Test Cases (")
                    .append(failedTests.size()).append(")</summary>");
                body.append("<ul style='margin-top:8px;'>");
                for (String test : failedTests) {
                    body.append("<li style='margin:5px 0; color:red;'>").append(test).append("</li>");
                }
                body.append("</ul>");
                body.append("</details>");
            }

            // ⚠️ Skipped Test Cases Dropdown
			/*
			 * if (!skippedTests.isEmpty()) {
			 * body.append("<details style='margin:10px 0;'>"); body.
			 * append("<summary style='color:orange; font-size:15px; font-weight:bold; cursor:pointer;'>⚠️ Skipped Test Cases ("
			 * ) .append(skippedTests.size()).append(")</summary>");
			 * body.append("<ul style='margin-top:8px;'>"); for (String test : skippedTests)
			 * {
			 * body.append("<li style='margin:5px 0; color:orange;'>").append(test).append(
			 * "</li>"); } body.append("</ul>"); body.append("</details>"); }
			 */

            body.append("</body></html>");

            message.setContent(body.toString(), "text/html; charset=utf-8");

            Transport.send(message);
            System.out.println("✅ Email with dropdown test case lists sent successfully!");

        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
    
    

	public void sendReportByEmail() { 
		
		
	}

	public static void sendReportWithSummary(int total, int passed, int failed, int skipped) {
		
		
	}
}
