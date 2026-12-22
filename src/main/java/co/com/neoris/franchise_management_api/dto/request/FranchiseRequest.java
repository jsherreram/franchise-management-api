package co.com.neoris.franchise_management_api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Request data used to create or rename a franchise.
 * 
 * @param name non-blank franchise name of at most 100 characters
 */
@Schema(description = "Request data used to create or rename a franchise")
public record FranchiseRequest(
        @Schema(
                description = "The name of the franchise",
                example = "Neoris Franchise",
                requiredMode = Schema.RequiredMode.REQUIRED,
                maxLength = 100
        )
        @NotBlank(message = "The name of the franchise cannot be blank")
        @Size(max = 100, message = "The name of the franchise cannot exceed 100 characters")
        String name
) {}
