package com.lbg.episp.payment.manager.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Error {

public String getCode() { return code; }

public String getMessage() { return message; }

public void setCode(String code) { this.code = code; }

public void setMessage(String message) { this.message = message; }

public void setStatusCode(int statusCode) { this.statusCode = statusCode; }

public int getStatusCode() { return statusCode; }

private String code;

private String message;

private int statusCode;

}