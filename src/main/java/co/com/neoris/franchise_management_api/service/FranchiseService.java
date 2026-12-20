package co.com.neoris.franchise_management_api.service;

import co.com.neoris.franchise_management_api.dto.request.FranchiseRequest;
import co.com.neoris.franchise_management_api.dto.response.FranchiseResponse;
import co.com.neoris.franchise_management_api.dto.response.MaxStockProductResponse;

import java.util.List;

/**
 * Operations for creating and renaming franchises.
 */
public interface FranchiseService {

    /**
     * Creates a franchise.
     *
     * @param request franchise name to save
     * @return the saved franchise response
     */
    FranchiseResponse saveFranchise(FranchiseRequest request);

    /**
     * Changes the name of an existing franchise.
     *
     * @param id identifier of the franchise to update
     * @param request replacement franchise name
     * @return the updated franchise response
     * @throws co.com.neoris.franchise_management_api.exception.ResourceNotFoundException if the franchise does not exist
     */
    FranchiseResponse updateFranchiseName(Long id, FranchiseRequest request);

    /**
     * Retrieves the products with the maximum stock for a given franchise.
     *
     * @param franchiseId identifier of the franchise
     * @return a list of products with the maximum stock
     * @throws co.com.neoris.franchise_management_api.exception.ResourceNotFoundException if the franchise does not exist
     */
    List<MaxStockProductResponse> getProductsWithMaxStock(Long franchiseId);

}
