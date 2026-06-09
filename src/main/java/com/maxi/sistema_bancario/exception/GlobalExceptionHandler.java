package com.maxi.sistema_bancario.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(SaldoInsuficienteException.class)
    public ResponseEntity<Map<String,String>>
    manejarSaldoInsuficiente(
            SaldoInsuficienteException ex){

        Map<String,String> respuesta = new HashMap<>();

        respuesta.put("error", ex.getMessage());

        return new ResponseEntity<>(
                respuesta,
                HttpStatus.CONFLICT
        );
    }

}
