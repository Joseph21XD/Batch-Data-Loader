package com.enigma.scheduler;

import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.log4j.Logger;
import org.apache.http.HttpResponse;
import org.apache.http.entity.StringEntity;
import org.apache.http.util.EntityUtils;

import com.enigma.boUtilities.Utilities;
import com.enigma.data.LoginRequest;
import com.enigma.data.LoginToken;

public class LoginController {

    private static final Logger logger = Logger.getLogger(LoginController.class.getName());

    public static LoginToken login(LoginRequest loginRequest, String endpoint) {
        try {
            String url = endpoint + "/biprws/logon/long";
            logger.debug("endpoint: " + url);
            try (CloseableHttpClient client = HttpClients.createDefault()) {
                HttpPost post = new HttpPost(url);
                post.setHeader("Accept", "application/json");
                post.setHeader("Content-Type", "application/json");

                post.setEntity(new StringEntity(Utilities.getJson(loginRequest), "UTF-8"));

                HttpResponse response = client.execute(post);
                int statusCode = response.getStatusLine().getStatusCode();
                String result = EntityUtils.toString(response.getEntity(), "UTF-8");

                logger.debug(statusCode + " - " + result);
                if (statusCode >= 200 && statusCode < 300) {
                    return Utilities.setToken(result);
                } else {
                    return null;
                }

            } catch (Exception e) {
                logger.error("Error in HttpClient connection",e);
            }
        } catch (Exception e) {
            logger.error("Error login on",e);
        }
        return null;
    }

    public static boolean logoff(LoginToken token, String endpoint) {
        try {
            String url = endpoint + "/biprws/logoff";
            logger.debug("endpoint: " + url);
            try (CloseableHttpClient client = HttpClients.createDefault()) {
                HttpPost post = new HttpPost(url);
                post.setHeader("Accept", "application/json");
                post.setHeader("X-SAP-LogonToken", token.getLogonToken());

                HttpResponse response = client.execute(post);
                int statusCode = response.getStatusLine().getStatusCode();
                String result = EntityUtils.toString(response.getEntity(), "UTF-8");
                logger.debug(statusCode + " - " + result);
                if (statusCode >= 200 && statusCode < 300) {
                    return true;
                } else {
                    return false;
                }
            } catch (Exception e) {
                logger.error("Error in HttpClient connection",e);
            }
        } catch (Exception e) {
            logger.error("Error login off",e);
        }
        return false;
    }

}
