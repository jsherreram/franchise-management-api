package co.com.neoris.franchise_management_api.dto.response;

/**
 * Product with the highest stock in a branch, returned in franchise stock summaries.
 * 
 * @param branchId identifier of the branch containing the product
 * @param branchName name of that branch
 * @param productId identifier of the product
 * @param productName product name
 * @param stock product stock quantity
 */
public record MaxStockProductResponse(
        Long branchId,
        String branchName,
        Long productId,
        String productName,
        Integer stock
) {}
