package com.enigma.wsConsumer;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.enigma.data.ISerializable;

public class WSRequest implements ISerializable {

    @JsonProperty("requierePDF")
    private int requierePDF;

    @JsonProperty("tipoDocumentoElectronico")
    private String tipoDocumentoElectronico;

    @JsonProperty("documentoICE")
    private String documentoICE;

    @JsonProperty("requiereXML")
    private int requiereXML;

    @JsonProperty("emisor")
    private int emisor;

    // Getters y Setters

    public WSRequest(int requierePDF, String tipoDocumentoElectronico, String documentoICE, int requiereXML,
            int emisor) {
        this.requierePDF = requierePDF;
        this.tipoDocumentoElectronico = tipoDocumentoElectronico;
        this.documentoICE = documentoICE;
        this.requiereXML = requiereXML;
        this.emisor = emisor;
    }

    public int getRequierePDF() {
        return requierePDF;
    }

    public void setRequierePDF(int requierePDF) {
        this.requierePDF = requierePDF;
    }

    public String getTipoDocumentoElectronico() {
        return tipoDocumentoElectronico;
    }

    public void setTipoDocumentoElectronico(String tipoDocumentoElectronico) {
        this.tipoDocumentoElectronico = tipoDocumentoElectronico;
    }

    public String getDocumentoICE() {
        return documentoICE;
    }

    public void setDocumentoICE(String documentoICE) {
        this.documentoICE = documentoICE;
    }

    public int getRequiereXML() {
        return requiereXML;
    }

    public void setRequiereXML(int requiereXML) {
        this.requiereXML = requiereXML;
    }

    public int getEmisor() {
        return emisor;
    }

    public void setEmisor(int emisor) {
        this.emisor = emisor;
    }

}
