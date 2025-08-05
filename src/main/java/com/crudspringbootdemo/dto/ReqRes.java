package com.crudspringbootdemo.dto;

import com.crudspringbootdemo.model.OurUsers;
import com.crudspringbootdemo.model.Titu;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReqRes {

    private int statusCode;
    private String error;
    private String token;
    private String refreshToken;
    private String expirationTime;
    private String name;
    private  String email;
    private String message;
    private  String role;
    private  String password;
    private List<Titu> titus;
    private OurUsers ourUsers;

}
