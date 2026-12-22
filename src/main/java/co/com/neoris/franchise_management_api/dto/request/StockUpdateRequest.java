package co.com.neoris.franchise_management_api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/**
 * Request data used to replace a product stock quantity.
 * 
 * @param stock required non-negative stock quantity
 */
@Schema(description = "Request data used to replace a product stock quantity")
public record StockUpdateRequest(
        @Schema(
                description = "The new stock quantity",
                example = "150",
                requiredMode = Schema.RequiredMode.REQUIRED,
                minimum = "0"
        )
        @NotNull(message = "Stock is required")
        @Min(value = 0, message = "Stock cannot be negative")
        Integer stock
) {}
