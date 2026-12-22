package co.com.neoris.franchise_management_api.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Product with the highest stock in a branch, returned in franchise stock summaries.
 * 
 * @param branchId identifier of the branch containing the product
 * @param branchName name of that branch
 * @param productId identifier of the product
 * @param productName product name
 * @param stock product stock quantity
 */
@Schema(description = "Product with the highest stock in a franchise branch")
public record MaxStockProductResponse(
        @Schema(
                description = "Identifier of the branch containing the product",
                example = "1"
        )
        Long branchId,

        @Schema(
                description = "Name of that branch",
                example = "Main Branch"
        )
        String branchName,

        @Schema(
                description = "Unique product identifier",
                example = "1"
        )
        Long productId,

        @Schema(
                description = "Product name",
                example = "Widget"
        )
        String productName,

        @Schema(
                description = "Product stock quantity",
                example = "100",
                minimum = "0"
        )
        Integer stock
) {}
