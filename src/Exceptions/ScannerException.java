package Exceptions;

public class ScannerException extends Exception{
    public ScannerException(int line, char at) {
        super("Invalid char at line:"+line+" char:"+at);
    }
}
