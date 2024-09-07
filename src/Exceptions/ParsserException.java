package Exceptions;

public class ParsserException extends Exception{
    public ParsserException(String type,String token) {
        super("invalid token "+type+" at "+token);
    }
}
