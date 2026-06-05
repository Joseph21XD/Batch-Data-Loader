package com.enigma.data;


public enum Status {
    PENDIENTE(0),
    ERROR_FISCO(2),
    ERROR_CAL(3),
    ERROR_MAIL(4),
    FINALIZADO(5),
    EN_COLA(7);


    private int valor;

    Status(int valor){
        this.valor=valor;
    }

    public int getValor(){
        return this.valor;
    }

    public static Status fromCodigo(int codigo) {
        for (Status tipo : values()) {
            if (tipo.getValor()==codigo) {
                return tipo;
            }
        }
        throw new IllegalArgumentException("Invalid code: " + codigo);
    }
}