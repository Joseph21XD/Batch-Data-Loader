package com.enigma.data;

public enum TipoFactura {
    CONTADO(0),
    CUOTAS(1),
    PLAZO(2);


    private int valor;

    TipoFactura(int valor){
        this.valor=valor;
    }

    public int getValor(){
        return this.valor;
    }

    public static TipoFactura fromCodigo(int codigo){
        for (TipoFactura tipo : values()) {
            if (tipo.getValor()==codigo) {
                return tipo;
            }
        }
        throw new IllegalArgumentException("Invalid code: " + codigo);
    }
}