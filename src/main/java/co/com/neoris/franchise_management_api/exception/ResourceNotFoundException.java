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

    /**
     * Creates a not-found exception for a specific resource type and identifier.
     *
     * @param resource type of the missing resource (e.g., "Franchise", "Branch", "Product")
     * @param id identifier of the missing resource
     */
    public ResourceNotFoundException(String resource, Long id) {

        super(resource + " with ID: " + id + " was not found.");
    }

}
