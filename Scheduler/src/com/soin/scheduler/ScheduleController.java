package com.enigma.scheduler;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;

import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.apache.log4j.Logger;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.enigma.boUtilities.Utilities;
import com.enigma.data.LoginToken;

public class ScheduleController {
    private static final Logger logger = Logger.getLogger(ScheduleController.class.getName());

    public static String getSchedules(int reportId, String endpoint, LoginToken token) {
        try {
            String url = endpoint + "/biprws/raylight/v1/documents/" + reportId + "/schedules/";
            logger.debug("endpoint: " + url);
            try (CloseableHttpClient client = HttpClients.createDefault()) {
                HttpGet post = new HttpGet(url);
                post.setHeader("Accept", "application/json");
                post.setHeader("X-SAP-LogonToken", token.getLogonToken());

                HttpResponse response = client.execute(post);
                int statusCode = response.getStatusLine().getStatusCode();
                String result = EntityUtils.toString(response.getEntity(), "UTF-8");

                logger.debug(statusCode + " - " + result);
                return result;

            } catch (Exception e) {
                logger.error("Error in HttpClient connection", e);
            }
        } catch (Exception e) {
            logger.error("Error getting schedules", e);
        }
        return null;
    }

    public static String getSchedule(int reportId, int scheduleId, String endpoint, LoginToken token) {
        try {
            String url = endpoint + "/biprws/raylight/v1/documents/" + reportId + "/schedules/" + scheduleId;
            logger.debug("endpoint: " + url);
            try (CloseableHttpClient client = HttpClients.createDefault()) {
                HttpGet post = new HttpGet(url);
                post.setHeader("Accept", "application/json");
                post.setHeader("X-SAP-LogonToken", token.getLogonToken());

                HttpResponse response = client.execute(post);
                int statusCode = response.getStatusLine().getStatusCode();
                String result = EntityUtils.toString(response.getEntity(), "UTF-8");

                if (statusCode == 200) {
                    ObjectMapper mapper = new ObjectMapper();
                    JsonNode rootNode = mapper.readTree(result);
                    return rootNode.path("schedule").path("status").path("$").asText();
                }
                return null;

            } catch (Exception e) {
                logger.error("Error in HttpClient connection", e);
            }
        } catch (Exception e) {
            logger.error("Error getting schedule", e);
        }
        return null;
    }

    public static int getDocumentId(String reportName, String endpoint, LoginToken token) {
        try {
            int limit = 50;
            int offset = 0;
            String url = endpoint + "/biprws/raylight/v1/documents?limit=" + limit + "&offset=" + offset;
            int intentos = 3;
            while (intentos > 0) {
                try (CloseableHttpClient client = HttpClients.createDefault()) {
                    HttpGet post = new HttpGet(url);
                    post.setHeader("Accept", "application/json");
                    post.setHeader("X-SAP-LogonToken", token.getLogonToken());

                    HttpResponse response = client.execute(post);
                    int statusCode = response.getStatusLine().getStatusCode();
                    String result = EntityUtils.toString(response.getEntity(), "UTF-8");
                    int reportId = Utilities.getReportId(reportName, result);
                    logger.debug(statusCode + " - " + result);
                    if (reportId != 0)
                        return reportId;
                    offset = offset + 50;

                } catch (Exception e) {
                    logger.error("Error in HttpClient connection", e);
                    return 0;
                }
                intentos--;
            }
        } catch (Exception e) {
            logger.error("Error getting document ID", e);
        }
        return 0;
    }

    public static int checkSession(String reportName, String endpoint, LoginToken token) {
        try {
            String url = endpoint + "/biprws/raylight/v1/documents/";
            try (CloseableHttpClient client = HttpClients.createDefault()) {
                HttpGet post = new HttpGet(url);
                post.setHeader("Accept", "application/json");
                post.setHeader("Content-Type", "application/json");
                post.setHeader("X-SAP-LogonToken", token.getLogonToken());

                HttpResponse response = client.execute(post);
                int statusCode = response.getStatusLine().getStatusCode();
                return statusCode;

            } catch (Exception e) {
                logger.error("Error in HttpClient connection", e);
            }
        } catch (Exception e) {
            logger.error("Error checking session", e);
        }
        return 404;
    }

    public static int schedule(int reportId, String jsonRequest, String endpoint, LoginToken token) {
        try {
            String url = endpoint + "/biprws/raylight/v1/documents/" + reportId + "/schedules/";
            logger.debug("endpoint: " + url);
            try (CloseableHttpClient client = HttpClients.createDefault()) {
                HttpPost post = new HttpPost(url);
                post.setHeader("Accept", "application/json");
                post.setHeader("Content-Type", "application/json");
                post.setHeader("X-SAP-LogonToken", token.getLogonToken());
                post.setEntity(new StringEntity(jsonRequest, "UTF-8"));

                HttpResponse response = client.execute(post);
                int statusCode = response.getStatusLine().getStatusCode();
                String result = EntityUtils.toString(response.getEntity(), "UTF-8");

                logger.info(statusCode + " - " + result);

                if (statusCode == 200) {
                    ObjectMapper mapper = new ObjectMapper();
                    JsonNode rootNode = mapper.readTree(result);
                    return rootNode.path("success").path("id").asInt();
                }

                return 0;

            } catch (Exception e) {
                logger.error("Error in HttpClient connection", e);
            }
        } catch (Exception e) {
            logger.error("Error scheduling", e);
        }
        return 0;
    }

    public static String getParameters(int reportId, LoginToken token, String endpoint) {
        try {
            String url = endpoint + "/biprws/raylight/v1/documents/" + reportId + "/parameters/";
            try (CloseableHttpClient client = HttpClients.createDefault()) {
                HttpGet post = new HttpGet(url);
                post.setHeader("Accept", "application/json");
                post.setHeader("X-SAP-LogonToken", token.getLogonToken());

                HttpResponse response = client.execute(post);
                int statusCode = response.getStatusLine().getStatusCode();
                String result = EntityUtils.toString(response.getEntity(), "UTF-8");

                System.out.println(statusCode);
                return result;

            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static String updateParameters(int reportId, String parameters, LoginToken token, String endpoint) {
        try {
            String url = endpoint + "/biprws/raylight/v1/documents/" + reportId + "/parameters/";
            try (CloseableHttpClient client = HttpClients.createDefault()) {
                HttpPut post = new HttpPut(url);
                post.setHeader("Accept", "application/json");
                post.setHeader("Content-Type", "application/json");
                post.setHeader("X-SAP-LogonToken", token.getLogonToken());
                post.setEntity(new StringEntity(parameters, "UTF-8"));
                HttpResponse response = client.execute(post);
                int statusCode = response.getStatusLine().getStatusCode();
                String result = EntityUtils.toString(response.getEntity(), "UTF-8");

                System.out.println(statusCode);
                return result;

            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static void refreshDocument(int reportId, LoginToken token, String endpoint) {
        try {
            String url = endpoint + "/biprws/raylight/v1/documents/" + reportId + "/refresh";
            try (CloseableHttpClient client = HttpClients.createDefault()) {
                HttpPost post = new HttpPost(url);
                post.setHeader("Accept", "application/json");
                post.setHeader("X-SAP-LogonToken", token.getLogonToken());

                HttpResponse response = client.execute(post);
                int statusCode = response.getStatusLine().getStatusCode();
                String result = EntityUtils.toString(response.getEntity(), "UTF-8");

                System.out.println(statusCode + "-" + result);

            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static int setParameters(int reportId, String endpoint, String wrapper, LoginToken token) {
        try {
            String url = endpoint + "/biprws/raylight/v1/documents/" + reportId + "/parameters";
            logger.info("endpoint: " + url);
            logger.info(wrapper);
            try (CloseableHttpClient client = HttpClients.createDefault()) {
                HttpPut post = new HttpPut(url);
                post.setHeader("Accept", "application/json");
                post.setHeader("Content-Type", "application/json");
                post.setHeader("X-SAP-LogonToken", token.getLogonToken());
                post.setEntity(new StringEntity(wrapper, "UTF-8"));
                HttpResponse response = client.execute(post);
                int statusCode = response.getStatusLine().getStatusCode();
                logger.debug(statusCode);
                return statusCode;

            } catch (Exception e) {
                e.printStackTrace();
                logger.error(e.getMessage());
            }
        } catch (Exception e) {
            e.printStackTrace();
            logger.error(e.getMessage());
        }
        return 404;
    }

    public static ByteArrayOutputStream getStreamPDF(int reportId, String endpoint, LoginToken token) {
        try {
            String url = endpoint + "/biprws/raylight/v1/documents/" + reportId + "/pages/";
            logger.info("endpoint: " + url);
            try (CloseableHttpClient client = HttpClients.createDefault()) {
                HttpGet post = new HttpGet(url);
                post.setHeader("Accept", "application/pdf");
                post.setHeader("X-SAP-LogonToken", token.getLogonToken());

                HttpResponse response = client.execute(post);
                int statusCode = response.getStatusLine().getStatusCode();
                HttpEntity entity = response.getEntity();
                logger.debug(statusCode);
                try (InputStream input = entity.getContent();
                        ByteArrayOutputStream baos = new ByteArrayOutputStream()) {

                    byte[] buffer = new byte[4096];
                    int bytesRead;
                    while ((bytesRead = input.read(buffer)) != -1) {
                        baos.write(buffer, 0, bytesRead);
                    }

                    return baos;
                }

            } catch (Exception e) {
                e.printStackTrace();
                logger.error(e.getMessage());
            }
        } catch (Exception e) {
            e.printStackTrace();
            logger.error(e.getMessage());
        }
        return null;
    }

}
