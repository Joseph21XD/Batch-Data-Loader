package com.enigma.emailDispatch;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.text.NumberFormat;
import java.time.format.TextStyle;
import java.util.Locale;
import java.util.Properties;
import javax.mail.Message;
import javax.mail.Multipart;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

import org.apache.log4j.Logger;

import com.enigma.data.Factura;

public class EmailFactory {

    private static final Logger logger = Logger.getLogger(EmailFactory.class.getName());

    private static String emailBodyTemplate = null;
    private static Properties properties;
    private static Session session;
    private static String rutaPdf;
    private static String rutaXml;

    public static boolean init(String ip, String port, String exchangeFrom, String exchangeUserName, String exchangePassword, String rutaPdf, String rutaXml) {
        try {
            logger.info("Initializing emails factory...");

            EmailFactory.rutaPdf=rutaPdf;
            EmailFactory.rutaXml=rutaXml;

            File file = new File("email_body_template.txt");
            FileReader fileReader = new FileReader(file);
            try (BufferedReader bufferReader = new BufferedReader(fileReader)) {
                String currentFileLine;
                emailBodyTemplate = "";

                while ((currentFileLine = bufferReader.readLine()) != null) {
                    emailBodyTemplate = emailBodyTemplate + currentFileLine + "\n";
                }

                emailBodyTemplate = emailBodyTemplate.replaceAll("\\|u00e1", "á");
                emailBodyTemplate = emailBodyTemplate.replaceAll("\\|u00e9", "é");
                emailBodyTemplate = emailBodyTemplate.replaceAll("\\|u00ed", "í");
                emailBodyTemplate = emailBodyTemplate.replaceAll("\\|u00f3", "ó");
                emailBodyTemplate = emailBodyTemplate.replaceAll("\\|u00fa", "ú");
                emailBodyTemplate = emailBodyTemplate.replaceAll("\\|u00c1", "Á");
                emailBodyTemplate = emailBodyTemplate.replaceAll("\\|u00c9", "É");
                emailBodyTemplate = emailBodyTemplate.replaceAll("\\|u00cd", "Í");
                emailBodyTemplate = emailBodyTemplate.replaceAll("\\|u00d3", "Ó");
                emailBodyTemplate = emailBodyTemplate.replaceAll("\\|u00da", "Ú");
                emailBodyTemplate = emailBodyTemplate.replaceAll("\\|u00f1", "ñ");
                emailBodyTemplate = emailBodyTemplate.replaceAll("\\|u00d1", "Ñ");
                emailBodyTemplate = emailBodyTemplate.replaceAll("\\|u00f6", "ö");
                emailBodyTemplate = emailBodyTemplate.replaceAll("\\|u00a1", "¡");
            }
            properties = new Properties();
            properties.put("mail.smtp.host", ip);
            properties.put("mail.smtp.port", port);
            properties.put("mail.smtp.mail.sender", exchangeFrom);
            properties.put("mail.smtp.user", exchangeUserName);
            session = Session.getInstance(properties,
            new javax.mail.Authenticator() {
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(exchangeUserName, exchangePassword);
                }
            });

            logger.info("Emails factory initialized.");
            return true;
        } catch (FileNotFoundException ex) {
            logger.error("Error while initializing emails factory, email body template file not found.", ex);
            return false;
        } catch (IOException ex) {
            logger.error(
                    "Error while initializing emails factory, error occured while reading email body template file.",
                    ex);
            return false;
        }
    }

    public static Session getSession() {
        return session;
    }

    public static String getEmailBodyTemplate() {
        return emailBodyTemplate;
    }

    public static Message buildEmail(Factura factura) {
        try {
            NumberFormat formatter = NumberFormat.getCurrencyInstance(Locale.US);
            Message message = new MimeMessage(session);
            Multipart multipart = new MimeMultipart();
            message.setFrom(new InternetAddress((String) session.getProperties().get("mail.smtp.mail.sender")));
            message.addRecipients(Message.RecipientType.TO, (new InternetAddress()).parse(factura.getEmail()));
            message.setSubject("Factura Tel: " + factura.getServiceId() + " - " + factura.getEndT().getMonthValue()
                    + " " + factura.getEndT().getYear());

            MimeBodyPart bodyPart = new MimeBodyPart();
            bodyPart.setHeader("Content-Type", "text/plain; charset=UTF-8");
            bodyPart.setText(emailBodyTemplate.replaceAll("ACMES", factura.getEndT().getMonth().getDisplayName(TextStyle.FULL, new Locale("es")))
                    .replaceAll("ACMONTO", formatter.format(Double.parseDouble(factura.getAmount())).replaceAll("[^\\d.,-]", "")), "UTF-8");
            multipart.addBodyPart(bodyPart);

            bodyPart = new MimeBodyPart();
            bodyPart.attachFile(rutaPdf + "/" + factura.getClaveHacienda() + ".pdf");
            multipart.addBodyPart(bodyPart);

            bodyPart = new MimeBodyPart();
            bodyPart.attachFile(rutaXml + "/" + factura.getClaveHacienda() + ".xml");
            multipart.addBodyPart(bodyPart);

            bodyPart = new MimeBodyPart();
            bodyPart.attachFile(rutaXml + "/" + factura.getClaveHacienda() + "_respuesta.xml");
            multipart.addBodyPart(bodyPart);

            message.setContent(multipart);

            return message;
        } catch (Exception e) {
            logger.error("Error generating bill "+factura.getPoid(), e);
        }
        return null;
    }

}
