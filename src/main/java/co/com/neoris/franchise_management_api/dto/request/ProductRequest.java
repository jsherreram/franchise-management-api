package co.com.neoris.franchise_management_api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Request data used to create a product.
 * 
 * @param name non-blank product name of at most 100 characters
 * @param stock required non-negative initial stock quantity
 */
@Schema(description = "Request data used to create a product")
public record ProductRequest(
        @Schema(
                description = "The name of the product",
                example = "Widget",
                requiredMode = Schema.RequiredMode.REQUIRED,
                maxLength = 100
        )
        @NotBlank(message = "The name of the product cannot be blank")
        @Size(max = 100, message = "The name of the product cannot exceed 100 characters")
        String name,

        @Schema(
                description = "The initial stock quantity",
                example = "100",
                requiredMode = Schema.RequiredMode.REQUIRED,
                minimum = "0"
        )
        @NotNull(message = "Stock is required")
        @Min(value = 0, message = "Stock cannot be negative")
        Integer stock
) {}
