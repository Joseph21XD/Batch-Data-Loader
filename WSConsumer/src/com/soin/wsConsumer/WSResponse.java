package com.enigma.wsConsumer;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.enigma.data.ISerializable;

public class WSResponse implements ISerializable {

    @JsonProperty("draw")
    private final int draw;

    @JsonProperty("recordsTotal")
    private final int recordsTotal;

    @JsonProperty("recordsFiltered")
    private final int recordsFiltered;

    @JsonProperty("aaData")
    private final List<Object> aaData;

    @JsonProperty("estado")
    private final String estado;

    @JsonProperty("status")
    private final int status;

    @JsonProperty("message")
    private final String message;

    @JsonProperty("listaObjetos")
    private final List<Objeto> listaObjetos;

    @JsonProperty("idTransaccion")
    private final String idTransaccion;

    @JsonProperty("code")
    private final String code;

    // Constructor para Jackson
    public WSResponse(
            @JsonProperty("draw") int draw,
            @JsonProperty("recordsTotal") int recordsTotal,
            @JsonProperty("recordsFiltered") int recordsFiltered,
            @JsonProperty("aaData") List<Object> aaData,
            @JsonProperty("estado") String estado,
            @JsonProperty("status") int status,
            @JsonProperty("message") String message,
            @JsonProperty("listaObjetos") List<Objeto> listaObjetos,
            @JsonProperty("idTransaccion") String idTransaccion,
            @JsonProperty("code") String code
    ) {
        this.draw = draw;
        this.recordsTotal = recordsTotal;
        this.recordsFiltered = recordsFiltered;
        this.aaData = aaData;
        this.estado = estado;
        this.status = status;
        this.message = message;
        this.listaObjetos = listaObjetos;
        this.idTransaccion = idTransaccion;
        this.code = code;
    }

    // Getters
    public int getDraw() {
        return draw;
    }

    public int getRecordsTotal() {
        return recordsTotal;
    }

    public int getRecordsFiltered() {
        return recordsFiltered;
    }

    public List<Object> getAaData() {
        return aaData;
    }

    public String getEstado() {
        return estado;
    }

    public int getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public List<Objeto> getListaObjetos() {
        return listaObjetos;
    }

    public String getIdTransaccion() {
        return idTransaccion;
    }

    public String getCode() {
        return code;
    }

    // Clase interna
    public static class Objeto {

        @JsonProperty("clave")
        private String clave;

        @JsonProperty("consecutivo")
        private final String consecutivo;

        @JsonProperty("fecha")
        private final String fecha;

        @JsonProperty("direccion")
        private final String direccion;

        @JsonProperty("tipoDoc")
        private final String tipoDoc;

        @JsonProperty("xml")
        private final String xml;

        @JsonProperty("xmlRespuesta")
        private final String xmlRespuesta;

        @JsonProperty("pdf")
        private final String pdf;

        @JsonProperty("wordAccesibilidad")
        private final String wordAccesibilidad;

        @JsonProperty("txtAccesibilidad")
        private final String txtAccesibilidad;

        @JsonProperty("csvAccesibilidad")
        private final String csvAccesibilidad;

        // Constructor para Jackson
        public Objeto(
                @JsonProperty("clave") String clave,
                @JsonProperty("consecutivo") String consecutivo,
                @JsonProperty("fecha") String fecha,
                @JsonProperty("direccion") String direccion,
                @JsonProperty("tipoDoc") String tipoDoc,
                @JsonProperty("xml") String xml,
                @JsonProperty("xmlRespuesta") String xmlRespuesta,
                @JsonProperty("pdf") String pdf,
                @JsonProperty("wordAccesibilidad") String wordAccesibilidad,
                @JsonProperty("txtAccesibilidad") String txtAccesibilidad,
                @JsonProperty("csvAccesibilidad") String csvAccesibilidad
        ) {
            this.clave = clave;
            this.consecutivo = consecutivo;
            this.fecha = fecha;
            this.direccion = direccion;
            this.tipoDoc = tipoDoc;
            this.xml = xml;
            this.xmlRespuesta = xmlRespuesta;
            this.pdf = pdf;
            this.wordAccesibilidad = wordAccesibilidad;
            this.txtAccesibilidad = txtAccesibilidad;
            this.csvAccesibilidad = csvAccesibilidad;
        }

        // Getters
        public String getClave() {
            return clave;
        }

        public void setClave(String clave){
            this.clave=clave;
        }

        public String getConsecutivo() {
            return consecutivo;
        }

        public String getFecha() {
            return fecha;
        }

        public String getDireccion() {
            return direccion;
        }

        public String getTipoDoc() {
            return tipoDoc;
        }

        public String getXml() {
            return xml;
        }

        public String getXmlRespuesta() {
            return xmlRespuesta;
        }

        public String getPdf() {
            return pdf;
        }

        public String getWordAccesibilidad() {
            return wordAccesibilidad;
        }

        public String getTxtAccesibilidad() {
            return txtAccesibilidad;
        }

        public String getCsvAccesibilidad() {
            return csvAccesibilidad;
        }
    }
}
