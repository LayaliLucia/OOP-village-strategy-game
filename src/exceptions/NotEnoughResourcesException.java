package exceptions;

public class NotEnoughResourcesException extends Exception {

    public NotEnoughResourcesException() {
        super();
    }

    public NotEnoughResourcesException(String s) {
        super(s);
    }
}
