package task5;

public class OutOfStockException extends RuntimeException{
    OutOfStockException(String message) {
        super(message);
    }
}
