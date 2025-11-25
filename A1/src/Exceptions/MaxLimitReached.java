package Exceptions;

public class MaxLimitReached extends RuntimeException {
    public MaxLimitReached(String message) {
        super(message);
    }
}
