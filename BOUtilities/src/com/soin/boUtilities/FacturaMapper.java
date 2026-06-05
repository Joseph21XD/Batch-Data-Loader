package com.enigma.boUtilities;

import java.sql.ResultSet;
import java.sql.SQLException;

import com.enigma.data.Factura;
import com.enigma.data.Status;
import com.enigma.data.TipoFactura;

public class FacturaMapper implements RowMapper<Factura>{

    @Override
    public Factura mapRow(ResultSet rs) throws SQLException {
        return new Factura(rs.getString("BILL_OBJ_ID0"),
        rs.getString("ACCOUNT_OBJ_ID0"),
        rs.getString("BILL_NO"),
        TipoFactura.fromCodigo(rs.getInt("TIPO_FACTURA")),
        Status.fromCodigo(rs.getInt("STATUS")),
        rs.getString("EMAIL"),
        rs.getString("SERVICEID"),
        Utilities.getLocalDate(rs.getString("END_T")),
        Utilities.getLocalDate(rs.getString("DUE_T")),
        rs.getString("DUE"),
        rs.getString("CLAVE_HACIENDA"),rs.getInt("LAST_CHANGE_T"));
    }
    
}