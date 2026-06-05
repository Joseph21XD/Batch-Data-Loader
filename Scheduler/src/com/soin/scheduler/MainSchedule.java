package com.enigma.scheduler;

import java.time.LocalDate;

import com.enigma.boUtilities.Config;
import com.enigma.data.Factura;
import com.enigma.data.LoginToken;
import com.enigma.data.Status;
import com.enigma.data.TipoFactura;

public class MainSchedule {
    public static void main(String[] args) {
        System.err.println("Hola Scheduler");
        Config.load();
        Schedule.init();
        Factura factura = new Factura("", "", "", TipoFactura.fromCodigo(0),Status.fromCodigo(0), "", "", LocalDate.now(), LocalDate.now(), "", "",0);
        LoginToken token=Schedule.connectionBOE();
        Schedule.scheduleBill(factura,token);
        Schedule.closeConnectionBOE(token);
    }
}
