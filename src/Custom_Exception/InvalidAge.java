package Custom_Exception;

import java.util.Scanner;

public class InvalidAge extends Exception
{
    public InvalidAge(String message) {
        super(message);}
    public InvalidAge(String message, Throwable cause) {
        super(message, cause);}
    public InvalidAge(Throwable cause) {
        super(cause);}
    public InvalidAge(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}



