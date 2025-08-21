package task4;

public class InvalidRatingException extends RuntimeException{
    InvalidRatingException(String message) {
        super(message);
    }
}
