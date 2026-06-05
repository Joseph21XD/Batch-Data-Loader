package com.enigma.wsConsumer;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Collections;

import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.apache.log4j.Logger;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.enigma.boUtilities.Utilities;

public class WSConnection {

    private static final Logger logger = Logger.getLogger(WSConnection.class.getName());
    private static String endpoint;
    private static String path;

    public static void init(String endpoint, String path) {
        WSConnection.endpoint = endpoint;
        WSConnection.path = path;
    }

    public static String getEndpoint() {
        return WSConnection.endpoint;
    }

    public static WSResponse getFactura(WSRequest request) {
        try {
            if (endpoint == null) {
                throw new IllegalStateException("WSConnection not initialized. Call init() first.");
            }
            try (CloseableHttpClient client = HttpClients.createDefault()) {
                HttpPost post = new HttpPost(endpoint);
                post.setHeader("Accept", "application/json");
                post.setHeader("Content-Type", "application/json");
                logger.debug(Utilities.getJson(request));
                post.setEntity(new StringEntity(Utilities.getJson(request), "UTF-8"));

                HttpResponse response = client.execute(post);
                int statusCode = response.getStatusLine().getStatusCode();
                if (statusCode == 200) {
                    InputStream content = response.getEntity().getContent();
                    ObjectMapper mapper = new ObjectMapper();
                    WSResponse respuesta = mapper.readValue(content, WSResponse.class);

                    logger.debug("Estado: " + respuesta.getEstado());
                    if (respuesta.getEstado().equals("1-Aceptado")) {
                        return respuesta;
                    }
                } else {
                    String body = EntityUtils.toString(response.getEntity(), "UTF-8");
                    logger.error("Error: status code " + statusCode + " " + body);
                }

            } catch (Exception e) {
                logger.error("Error in HttpClient connection",e);
            }
        } catch (Exception e) {
            logger.error("Error getting bill in fisco",e);
        }
        return null;
    }

    public static boolean generarXml(WSResponse response) {
        try {
            Files.write(
                    Paths.get(path + response.getListaObjetos().get(0).getClave() + ".xml"),
                    Collections.singletonList(response.getListaObjetos().get(0).getXml()),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING);

            Files.write(
                    Paths.get(path + response.getListaObjetos().get(0).getClave() + "_respuesta.xml"),
                    Collections.singletonList(response.getListaObjetos().get(0).getXmlRespuesta()),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING);
            return true;
        } catch (IOException e) {
            logger.error("Error saving files",e);
        }
        return false;
    }

}
