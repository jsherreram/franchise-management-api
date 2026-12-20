package co.com.neoris.franchise_management_api.service;

import co.com.neoris.franchise_management_api.dto.request.ProductNameUpdateRequest;
import co.com.neoris.franchise_management_api.dto.request.ProductRequest;
import co.com.neoris.franchise_management_api.dto.request.StockUpdateRequest;
import co.com.neoris.franchise_management_api.dto.response.ProductResponse;

/**
 * Operations for creating, deleting, and updating branch products.
 */
public interface ProductService {

    /**
     * Creates a product in the specified branch.
     *
     * @param branchId identifier of the target branch
     * @param request product name and initial stock
     * @return the saved product response
     * @throws co.com.neoris.franchise_management_api.exception.ResourceNotFoundException if the branch does not exist
     */
    ProductResponse saveProduct(Long branchId, ProductRequest request);

    /**
     * Deletes a product only when it belongs to the specified branch.
     *
     * @param branchId identifier of the expected branch
     * @param productId identifier of the product to delete
     * @throws co.com.neoris.franchise_management_api.exception.ResourceNotFoundException if the product or branch association does not exist
     */
    void deleteProduct(Long branchId, Long productId);

    /**
     * Replaces the stock quantity for an existing product.
     *
     * @param id identifier of the product to update
     * @param request new stock quantity
     * @return the updated product response
     * @throws co.com.neoris.franchise_management_api.exception.ResourceNotFoundException if the product does not exist
     */
    ProductResponse updateProductStock(Long id, StockUpdateRequest request);

    /**
     * Changes the name of an existing product.
     *
     * @param id identifier of the product to update
     * @param request replacement product name
     * @return the updated product response
     * @throws co.com.neoris.franchise_management_api.exception.ResourceNotFoundException if the product does not exist
     */
    ProductResponse updateProductName(Long id, ProductNameUpdateRequest request);

}
