package co.com.neoris.franchise_management_api.dto.response;

/**
 * Product data returned by the API.
 * 
 * @param id product identifier
 * @param name product name
 * @param stock current stock quantity
 * @param branch branch and parent franchise summary
 */
public record ProductResponse(
        Long id,
        String name,
        Integer stock,
        BranchResponse branch
) {}
