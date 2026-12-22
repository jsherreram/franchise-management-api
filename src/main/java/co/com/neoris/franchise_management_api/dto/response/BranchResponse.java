package co.com.neoris.franchise_management_api.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Branch data returned by the API.
 * 
 * @param id branch identifier
 * @param name branch name
 * @param franchise parent franchise summary
 */
@Schema(description = "Branch information returned by the API")
public record BranchResponse(
        @Schema(
                description = "Unique branch identifier",
                example = "1"
        )
        Long id,

        @Schema(
                description = "Branch name",
                example = "Main Branch"
        )
        String name,

        @Schema(
                description = "Parent franchise information"
        )
        FranchiseResponse franchise
) {}
