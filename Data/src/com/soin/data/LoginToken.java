package com.enigma.data;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LoginToken implements ISerializable {

    @JsonProperty("logonToken")
    private String logonToken;

    public LoginToken() {
    }

    public String getLogonToken() {
        return logonToken;
    }

    public void setLogonToken(String logonToken) {
        this.logonToken = logonToken;
    }

    @Override
    public String toString() {
        return "LoginResponse{logonToken='" + logonToken + "'}";
    }
}

