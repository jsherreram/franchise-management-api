package co.com.neoris.franchise_management_api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Request data used to create or rename a branch.
 * 
 * @param name non-blank branch name of at most 100 characters
 */
@Schema(description = "Request data used to create or rename a branch")
public record BranchRequest(
        @Schema(
                description = "The name of the branch",
                example = "Downtown Branch",
                requiredMode = Schema.RequiredMode.REQUIRED,
                maxLength = 100
        )
        @NotBlank(message = "The name of the branch cannot be blank")
        @Size(max = 100, message = "The name of the branch cannot exceed 100 characters")
        String name
) {}
