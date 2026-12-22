package co.com.neoris.franchise_management_api.controller;

import co.com.neoris.franchise_management_api.dto.request.FranchiseRequest;
import co.com.neoris.franchise_management_api.dto.response.FranchiseResponse;
import co.com.neoris.franchise_management_api.dto.response.MaxStockProductResponse;
import co.com.neoris.franchise_management_api.service.FranchiseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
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

import java.util.List;

/**
 * Provides HTTP endpoints for creating and renaming franchises.
 */
@Tag(
        name = "Franchises",
        description = "Operations for managing franchises"
)
@RestController
@RequestMapping("/api/v1/franchises")
public class FranchiseController {

    /**
     * Application service used to manage franchises.
     */
    private final FranchiseService franchiseService;

    /**
     * Creates the controller with its franchise service dependency.
     *
     * @param franchiseService service that performs franchise operations
     */
    public FranchiseController(FranchiseService franchiseService) {

        this.franchiseService = franchiseService;
    }

    /**
     * Creates a franchise.
     *
     * @param request validated franchise name
     * @return the created franchise with HTTP 201 status
     */
    @Operation(
            summary = "Create a franchise",
            description = "Creates a new franchise with the provided name."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Franchise created successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = FranchiseResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid franchise data",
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
    @PostMapping()
    public ResponseEntity<FranchiseResponse> createFranchise(@Valid @RequestBody FranchiseRequest request) {

        FranchiseResponse response = franchiseService.saveFranchise(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    /**
     * Updates the name of an existing franchise.
     *
     * @param id identifier of the franchise to rename
     * @param request validated replacement franchise name
     * @return the updated franchise with HTTP 200 status
     */
    @Operation(
            summary = "Update franchise name",
            description = "Updates the name of an existing franchise."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Franchise updated successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(
                                    implementation = FranchiseResponse.class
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
    @PatchMapping("/{id}")
    public ResponseEntity<FranchiseResponse> updateFranchiseName(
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
            @PathVariable @Positive Long id,
            @Valid @RequestBody FranchiseRequest request) {

        FranchiseResponse response = franchiseService.updateFranchiseName(id, request);

        return ResponseEntity.ok(response);
    }

    /**
     * Retrieves the products with the maximum stock for a franchise.
     *
     * @param id identifier of the franchise
     * @return a list of products with maximum stock and HTTP 200 status
     */
    @Operation(
            summary = "Get products with maximum stock",
            description = """
                Retrieves the products with the highest stock
                for each branch belonging to the specified franchise.
                """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Products retrieved successfully",
                    content = @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(
                                    schema = @Schema(
                                            implementation = MaxStockProductResponse.class
                                    )
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid franchise identifier",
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
    @GetMapping("/{id}/products/max-stock")
    public ResponseEntity<List<MaxStockProductResponse>> getProductsWithMaxStock(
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
            @PathVariable @Positive Long id) {

        List<MaxStockProductResponse> response = franchiseService.getProductsWithMaxStock(id);

        return ResponseEntity.ok(response);
    }

}
