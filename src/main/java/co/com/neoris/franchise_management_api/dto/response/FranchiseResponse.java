package co.com.neoris.franchise_management_api.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Franchise data returned by the API.
 * 
 * @param id franchise identifier
 * @param name franchise name
 */
@Schema(description = "Franchise information returned by the API")
public record FranchiseResponse(
        @Schema(
                description = "Unique franchise identifier",
                example = "1"
        )
        Long id,

        @Schema(
                description = "Franchise name",
                example = " Neoris Franchise"
        )
        String name
) {}
