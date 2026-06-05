package com.enigma.dbConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.enigma.boUtilities.FacturaMapper;
import com.enigma.data.Factura;
import com.enigma.data.Status;

public class QueryRepository {

    private static final Logger logger = Logger.getLogger(QueryRepository.class.getName());
    private static int delay;

    public static void init(int bills_delay) {
        delay=bills_delay*60;
    }

    public static boolean updateEstado(Factura factura) {
        boolean estado = false;
        String query = "UPDATE ICE_BILLS_VOLUME_BO_T SET STATUS = ? , MOD_T= MOD_T + ? WHERE BILL_OBJ_ID0 = ?";

        try (Connection connection = DBConnectionManager.getConnection();
                PreparedStatement pstmt = connection.prepareStatement(query)) {

            pstmt.setInt(1, factura.getStatus().getValor());
            pstmt.setInt(2, delay);
            pstmt.setString(3, factura.getPoid());

            int filasAfectadas = pstmt.executeUpdate();
            estado = filasAfectadas > 0;
            logger.info("Bill updated: " + factura.getPoid() + " (affected rows: " + filasAfectadas + ")");

        } catch (SQLException e) {
            logger.error("Error updating bill in updateEstado: " + e.getMessage(), e);
        }

        return estado;
    }

    public static boolean updateEstado(Factura factura, Status status) {
        boolean estado = false;
        String query = "UPDATE ICE_BILLS_VOLUME_BO_T SET STATUS = ? WHERE BILL_OBJ_ID0 = ?";

        try (Connection connection = DBConnectionManager.getConnection();
                PreparedStatement pstmt = connection.prepareStatement(query)) {

            pstmt.setInt(1, status.getValor());
            pstmt.setString(2, factura.getPoid());

            int filasAfectadas = pstmt.executeUpdate();
            estado = filasAfectadas > 0;
            logger.info("Bill updated: " + factura.getPoid() + " (affected rows: " + filasAfectadas + ")");

        } catch (SQLException e) {
            logger.error("Error updating bill in updateEstado: " + e.getMessage(), e);
        }

        return estado;
    }

    public static boolean updateHacienda(Factura factura) {
        boolean estado = false;
        String query = "UPDATE ICE_GEPA_BILL_ADJ_T SET SECUENCIA_HACIENDA = ?, CLAVE_HACIENDA = ?, FECHA_HORA_HACIENDA = ? WHERE POID_BILL_ADJ_ID0 = ?";

        try (Connection connection = DBConnectionManager.getConnection();
                PreparedStatement pstmt = connection.prepareStatement(query)) {

            pstmt.setString(1, factura.getSecuenciaHacienda());
            pstmt.setString(2, factura.getClaveHacienda());
            pstmt.setString(3, factura.getFechaHacienda());
            pstmt.setString(4, factura.getPoid());

            int filasAfectadas = pstmt.executeUpdate();
            estado = filasAfectadas > 0;
            logger.info("Fisco updated for bill: " + factura.getPoid() + " (affected rows: " + filasAfectadas + ")");

        } catch (SQLException e) {
            logger.error("Error updating bill in updateHacienda: " + e.getMessage(), e);
        }

        return estado;
    }

    public static List<Factura> getFacturas() {
        List<Factura> results = new ArrayList<>();
        long timestampSegundos = (Instant.now().getEpochSecond()) - delay;
        String sql = "SELECT DISTINCT B.BILL_OBJ_ID0, B.ACCOUNT_OBJ_ID0, B.BILL_NO, 0 AS TIPO_FACTURA,B.STATUS, nvl(pit.EMAIL_ADDR, pit.DELIVERY_DESCR) AS EMAIL, " +
                "DEV.ID_VIRTUAL AS SERVICEID, BT.END_T, BT.DUE_T, BT.DUE, GEPA.CLAVE_HACIENDA, B.LAST_CHANGE_T " +
                "FROM ICE_BILLS_VOLUME_BO_T B " +
                "JOIN ICE_DEVICES_VOLUME_T DEV ON DEV.BILL_OBJ_ID0 = B.BILL_OBJ_ID0 " +
                "JOIN BILL_T BT ON BT.POID_ID0 = B.BILL_OBJ_ID0 " +
                "JOIN PAYINFO_T PT ON PT.ACCOUNT_OBJ_ID0 = B.ACCOUNT_OBJ_ID0 " +
                "JOIN PAYINFO_INV_T PIT ON PT.POID_ID0 = PIT.OBJ_ID0 AND nvl(pit.EMAIL_ADDR, pit.DELIVERY_DESCR) IS NOT NULL "
                +
                "LEFT JOIN ICE_GEPA_BILL_ADJ_T GEPA ON GEPA.POID_BILL_ADJ_ID0 = B.BILL_OBJ_ID0 " +
                "WHERE B.STATUS < 5 and (B.MOD_T-3600)<B.CREATED_T and B.MOD_T<" + timestampSegundos;

        FacturaMapper mapper = new FacturaMapper();

        try (Connection conn = DBConnectionManager.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Factura factura = mapper.mapRow(rs);
                QueryRepository.updateEstado(factura, Status.EN_COLA);
                results.add(factura);
            }

        } catch (SQLException e) {
            logger.error("Error seaching bills: " + e.getMessage(), e);
        }

        return results;
    }

    public static boolean updateScheduleId(Factura factura) {
        boolean estado = false;
        String query = "UPDATE ICE_BILLS_VOLUME_BO_T SET LAST_CHANGE_T = ? WHERE BILL_OBJ_ID0 = ?";

        try (Connection connection = DBConnectionManager.getConnection();
                PreparedStatement pstmt = connection.prepareStatement(query)) {

            pstmt.setInt(1, factura.getScheduleId());
            pstmt.setString(2, factura.getPoid());

            int filasAfectadas = pstmt.executeUpdate();
            estado = filasAfectadas > 0;
            logger.info("Bill updated: " + factura.getPoid() + " (affected rows: " + filasAfectadas + ")");

        } catch (SQLException e) {
            logger.error("Error updating bill in updateEstado: " + e.getMessage(), e);
        }

        return estado;
    }
}
