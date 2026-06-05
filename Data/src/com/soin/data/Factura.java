package com.enigma.data;

import java.time.LocalDate;

public class Factura {

    private String poid;
    private String account;
    private String bill_no;
    private TipoFactura tipoFactura;
    private String email;
    private String serviceId;
    private LocalDate endT;
    private LocalDate dueT;
    private String amount;
    private String claveHacienda;
    private String secuenciaHacienda;
    private String fechaHacienda;
    private Status status;
    private int scheduleId;  

    public Factura(String poid, String account, String bill_no, TipoFactura tipoFactura, Status status, String email, String serviceId,
            LocalDate endT, LocalDate dueT, String amount, String claveHacienda, int scheduleId) {
        this.poid = poid;
        this.account = account;
        this.bill_no = bill_no;
        this.tipoFactura = tipoFactura;
        this.status = (status!=null)?status:Status.PENDIENTE;
        this.email = email;
        this.serviceId = serviceId;
        this.endT = endT;
        this.dueT = dueT;
        this.amount = amount;
        this.claveHacienda = claveHacienda;
        this.scheduleId = scheduleId;
    }

    public Factura(String poid) {
        this.poid = poid;
    }

    public String getPoid() {
        return poid;
    }

    public String getAccount() {
        return account;
    }

    public String getBill_no() {
        return bill_no;
    }

    public TipoFactura getTipoFactura() {
        return tipoFactura;
    }

    public String getEmail() {
        return email;
    }

    public String getServiceId() {
        return serviceId;
    }

    public String getAmount() {
        return amount;
    }

    public String getClaveHacienda() {
        return claveHacienda;
    }

    public void setClaveHacienda(String claveHacienda){
        this.claveHacienda = claveHacienda;
    }

    public LocalDate getEndT() {
        return endT;
    }

    public LocalDate getDueT() {
        return dueT;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }


    @Override
    public String toString() {
        return "Factura [poid=" + poid + ", account=" + account + ", bill_no=" + bill_no + ", tipoFactura="
                + tipoFactura + ", email=" + email + ", serviceId=" + serviceId + ", endT=" + endT + ", dueT=" + dueT
                + ", amount=" + amount + ", claveHacienda=" + claveHacienda + ", secuenciaHacienda=" + secuenciaHacienda
                + ", fechaHacienda=" + fechaHacienda + ", status=" + status + "]";
    }

    public String getSecuenciaHacienda() {
        return secuenciaHacienda;
    }

    public void setSecuenciaHacienda(String secuenciaHacienda) {
        this.secuenciaHacienda = secuenciaHacienda;
    }

    public String getFechaHacienda() {
        return fechaHacienda;
    }

    public void setFechaHacienda(String fechaHacienda) {
        this.fechaHacienda = fechaHacienda;
    }

    public void setEmail(String email) {
        this.email=email;
    }

    public int getScheduleId(){
        return this.scheduleId;
    }

    public void setScheduleId(int estado) {
        this.scheduleId=estado;
    }

    
    
}
