package co.com.neoris.franchise_management_api.dto.response;

/**
 * Branch data returned by the API.
 * 
 * @param id branch identifier
 * @param name branch name
 * @param franchise parent franchise summary
 */
public record BranchResponse(
        Long id,
        String name,
        FranchiseResponse franchise
) {}
