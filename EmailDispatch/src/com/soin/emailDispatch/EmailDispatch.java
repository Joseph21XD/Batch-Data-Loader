package com.enigma.emailDispatch;


import javax.mail.Transport;

import org.apache.log4j.Logger;

import com.enigma.data.Factura;

public class EmailDispatch {

    private static final Logger logger = Logger.getLogger(EmailDispatch.class.getName());

    public static boolean sendBill(Factura factura){
        logger.debug("sending bill "+factura.getPoid()+"...");
        try {
            Transport transport = EmailFactory.getSession().getTransport("smtp");
            transport.send(EmailFactory.buildEmail(factura));
            return true;
        } 
        catch (Exception e) {
            logger.error("Error sending bill "+factura.getPoid(), e);
        }
        return false;
    }
    
}
