package exceptions;

public class ParserException extends Exception {
    public ParserException(String type, String token) {
        super("invalid token "+type+" at "+token);
    }
}
