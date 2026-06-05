package com.enigma.wsConsumer;

import java.io.UnsupportedEncodingException;

import org.apache.log4j.PropertyConfigurator;

import com.fasterxml.jackson.core.JsonProcessingException;

public class MainWS {
    public static void main(String[] args) throws JsonProcessingException, UnsupportedEncodingException {
        PropertyConfigurator.configure("log4j.properties");
        WSConnection.init("https://cert.ice.go.cr/FiscoWeb/DocumentosConsultaClave.do","/output/FACTURACION_VENTA/XML/");
        WSRequest request = new WSRequest(1,"01","339828263902131252 0",1,2);
        WSResponse response = WSConnection.getFactura(request);
        WSConnection.generarXml(response);
    }
}
