package br.com.account.account.exception;

public class InvalidBalanceAccontException extends RuntimeException{
    public InvalidBalanceAccontException(String msg){
        super(msg);
    }

}
