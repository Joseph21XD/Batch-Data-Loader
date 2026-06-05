package com.enigma.boUtilities;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Arrays;
import java.util.List;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.enigma.data.Factura;
import com.enigma.data.ISerializable;
import com.enigma.data.LoginToken;

public class Utilities {

    public static String getJson(ISerializable serializable)
            throws JsonProcessingException, UnsupportedEncodingException {
        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(serializable);
        return json;
    }

    public static LoginToken setToken(String result) throws JsonMappingException, JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(result, LoginToken.class);
    }

    public static int getReportId(String reportName, String result)
            throws JsonMappingException, JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(result);
        JsonNode documents = root.path("documents").path("document");

        for (JsonNode doc : documents) {
            if (reportName.equals(doc.path("name").asText())) {
                int id = doc.path("id").asInt();
                return id;
            }
        }
        return 0;
    }

    public static LocalDate getLocalDate(String timestamp) {
        return Instant.ofEpochSecond(Long.parseLong(timestamp)).atZone(ZoneId.systemDefault()).toLocalDate();
    }

    public static String readTemplateFile(String path) throws IOException{
        return new String(Files.readAllBytes(Paths.get(path)));
    }

    public static String formatDate(String fecha) {
        return fecha.split("T")[0]+" "+fecha.split("T")[1].split("-")[0];
    }

    public static boolean checkFiles(Factura fact) {
        try{
        List<String> files = Arrays.asList(
            Config.DIRECTORIO_PDF+fact.getClaveHacienda()+".pdf",
            Config.DIRECTORIO_XML+fact.getClaveHacienda()+".xml",
            Config.DIRECTORIO_XML+fact.getClaveHacienda()+"_respuesta.xml");

            boolean allExist = files.stream().allMatch(path -> Files.exists(Paths.get(path)));
            return allExist;
        } catch(Exception e){
            return false;
        }
    }

}
