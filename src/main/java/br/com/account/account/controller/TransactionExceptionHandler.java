package br.com.account.account.controller;

import br.com.account.account.dto.ErrorDTO;
import br.com.account.account.exception.InvalidAccountException;
import br.com.account.account.exception.InvalidBalanceAccontException;
import br.com.account.account.exception.InvalidTransferException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class TransactionExceptionHandler {

    @ExceptionHandler(InvalidAccountException.class)
    public ResponseEntity<ErrorDTO> handleInvalidAccount(InvalidAccountException ex){
        return ResponseEntity.status(404).body(new ErrorDTO(ex.getMessage()));
    }

    @ExceptionHandler(InvalidBalanceAccontException.class)
    public ResponseEntity<ErrorDTO> handleInvalidBalance(InvalidBalanceAccontException ex){
        return ResponseEntity.status(400).body(new ErrorDTO(ex.getMessage()));
    }

    @ExceptionHandler(InvalidTransferException.class)
    public ResponseEntity<ErrorDTO> handleInvalidTransfer(InvalidTransferException ex){
        return ResponseEntity.status(400).body(new ErrorDTO(ex.getMessage()));
    }


}
