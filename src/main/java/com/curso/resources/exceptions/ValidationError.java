package com.curso.resources.exceptions;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.ArrayList;
import java.util.List;

public class ValidationError extends  StandardError{

    private List<FieldMessage> erros = new ArrayList<>();

    public  ValidationError(Long timeStamp, Integer status, String error, String message, String path){
        super(timeStamp, status, error, message, path);
    }

    public  List<FieldMessage> getErros(){
        return  erros;
    }

    public void addErros (String fieldName, String message){
        this.erros.add(new FieldMessage(fieldName, message));
    }



}
