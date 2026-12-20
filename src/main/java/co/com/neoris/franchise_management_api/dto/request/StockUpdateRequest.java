package co.com.neoris.franchise_management_api.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/**
 * Request data used to replace a product stock quantity.
 * 
 * @param stock required non-negative stock quantity
 */
public record StockUpdateRequest(
        @NotNull(message = "Stock is required")
        @Min(value = 0, message = "Stock cannot be negative")
        Integer stock
) {}
