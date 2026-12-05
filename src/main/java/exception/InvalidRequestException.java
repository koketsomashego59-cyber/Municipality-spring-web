package exception;

/**
 * Q6.2 - thrown when a service request fails validation (missing fields, unknown request type, too long).
 */
public class InvalidRequestException extends RuntimeException {

    public InvalidRequestException(String message) {
        super(message);
    }
}
