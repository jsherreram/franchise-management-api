package co.com.neoris.franchise_management_api.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Product data returned by the API.
 * 
 * @param id product identifier
 * @param name product name
 * @param stock current stock quantity
 * @param branch branch and parent franchise summary
 */
@Schema(description = "Product information returned by the API")
public record ProductResponse(
        @Schema(
                description = "Unique product identifier",
                example = "1"
        )
        Long id,

        @Schema(
                description = "Product name",
                example = "Widget"
        )
        String name,

        @Schema(
                description = "Current available stock quantity",
                example = "100",
                minimum = "0"
        )
        Integer stock,

        @Schema(
                description = "Branch information where the product belongs"
        )
        BranchResponse branch
) {}
