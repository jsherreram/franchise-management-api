package co.com.neoris.franchise_management_api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Request data used to rename a product.
 * 
 * @param name non-blank product name of at most 100 characters
 */
@Schema(description = "Request data used to rename a product")
public record ProductNameUpdateRequest(
        @Schema(
                description = "The new name of the product",
                example = "Updated Widget",
                requiredMode = Schema.RequiredMode.REQUIRED,
                maxLength = 100
        )
        @NotBlank(message = "The name of the product cannot be blank")
        @Size(max = 100, message = "The name of the product cannot exceed 100 characters")
        String name
) {}
