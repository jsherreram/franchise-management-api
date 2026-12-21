package co.com.neoris.franchise_management_api.exception;

/**
 * Signals that a requested franchise, branch, or product could not be found.
 */
public class ResourceNotFoundException extends RuntimeException {

    /**
     * Creates a not-found exception with a descriptive message.
     *
     * @param message explanation of the missing resource
     */
    public ResourceNotFoundException(String message) {

        super(message);
    }

}
