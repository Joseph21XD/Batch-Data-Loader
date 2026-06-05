package com.enigma.data;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LoginRequest implements ISerializable {
    
    @JsonProperty("userName")
    private String username;

    @JsonProperty("password")
    private String password;

    @JsonProperty("auth")
    private String auth;

    public LoginRequest(){}

    public LoginRequest(String userName, String password, String auth){
        this.username=userName;
        this.password=password;
        this.auth=auth;
    }
}
