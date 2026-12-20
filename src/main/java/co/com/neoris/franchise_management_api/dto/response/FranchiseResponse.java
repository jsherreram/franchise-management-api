package co.com.neoris.franchise_management_api.dto.response;

/**
 * Franchise data returned by the API.
 * 
 * @param id franchise identifier
 * @param name franchise name
 */
public record FranchiseResponse(
        Long id,
        String name
) {}
