package br.com.account.account.exception;

public class InvalidTransferException extends RuntimeException{
    public InvalidTransferException(String msg){
        super(msg);
    }
}
