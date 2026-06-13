package com.lbg.episp.payment.manager.exception;
import lombok.Getter;
import org.apache.http.HttpException;
import org.springframework.http.HttpStatus;

@Getter
public class BadRequestException extends HttpException {

    public BadRequestException(String code, String message) {
        super(code, message, HttpStatus.BAD_REQUEST);
    }

}