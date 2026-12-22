package co.com.neoris.franchise_management_api.controller;

import co.com.neoris.franchise_management_api.dto.request.BranchRequest;
import co.com.neoris.franchise_management_api.dto.response.BranchResponse;
import co.com.neoris.franchise_management_api.service.BranchService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Provides HTTP endpoints for creating and renaming franchise branches.
 */
@Tag(
        name = "Branches",
        description = "Operations for managing franchise branches"
)
@RestController
@RequestMapping("/api/v1")
public class BranchController {

    /**
     * Application service used to manage branches.
     */
    private final BranchService branchService;

    /**
     * Creates the controller with its branch service dependency.
     *
     * @param branchService service that performs branch operations
     */
    public BranchController(BranchService branchService) {

        this.branchService = branchService;
    }

    /**
     * Creates a branch under the specified franchise.
     *
     * @param franchiseId identifier of the parent franchise
     * @param request validated branch name
     * @return the created branch with HTTP 201 status
     */
    @Operation(
            summary = "Create a branch",
            description = "Creates a new branch associated with an existing franchise."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Branch created successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = BranchResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid branch data",
                    content = @Content(
                            mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Franchise not found",
                    content = @Content(
                            mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error",
                    content = @Content(
                            mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class)
                    )
            )
    })
    @PostMapping("/franchises/{franchiseId}/branches")
    public ResponseEntity<BranchResponse> createBranch(
            @Parameter(
                    description = "Unique franchise identifier",
                    example = "1",
                    required = true,
                    schema = @Schema(
                            type = "integer",
                            format = "int64",
                            minimum = "1"
                    )
            )
            @PathVariable @Positive Long franchiseId,
            @Valid @RequestBody BranchRequest request) {

        BranchResponse response = branchService.saveBranch(franchiseId, request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    /**
     * Updates the name of an existing branch.
     *
     * @param id identifier of the branch to rename
     * @param request validated replacement branch name
     * @return the updated branch with HTTP 200 status
     */
    @Operation(
            summary = "Update branch name",
            description = "Updates the name of an existing branch."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Branch updated successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(
                                    implementation = BranchResponse.class
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request",
                    content = @Content(
                            mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Branch not found",
                    content = @Content(
                            mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error",
                    content = @Content(
                            mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class)
                    )
            )
    })
    @PatchMapping("/branches/{id}")
    public ResponseEntity<BranchResponse> updateBranchName(
            @Parameter(
                    description = "Unique branch identifier",
                    example = "1",
                    required = true,
                    schema = @Schema(
                            type = "integer",
                            format = "int64",
                            minimum = "1"
                    )
            )
            @PathVariable @Positive Long id,
            @Valid @RequestBody BranchRequest request) {

        BranchResponse response = branchService.updateBranchName(id, request);

        return ResponseEntity.ok(response);
    }

}
