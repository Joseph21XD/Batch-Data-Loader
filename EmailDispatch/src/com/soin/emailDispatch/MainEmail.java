package com.enigma.emailDispatch;

import org.apache.log4j.PropertyConfigurator;

public class MainEmail {
    public static void main(String[] args) {
        PropertyConfigurator.configure("log4j.properties");
        EmailFactory.init("smtpapl.correo.ice", "25", "FacturaDigital@ice.go.cr", "Icetel@ice.go.cr","","","");
        
    }
}
