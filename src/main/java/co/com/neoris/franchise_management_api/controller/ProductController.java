package co.com.neoris.franchise_management_api.controller;

import co.com.neoris.franchise_management_api.dto.request.ProductNameUpdateRequest;
import co.com.neoris.franchise_management_api.dto.request.ProductRequest;
import co.com.neoris.franchise_management_api.dto.request.StockUpdateRequest;
import co.com.neoris.franchise_management_api.dto.response.ProductResponse;
import co.com.neoris.franchise_management_api.service.ProductService;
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
 * Provides HTTP endpoints for managing branch products and stock.
 */
@Tag(
        name = "Products",
        description = "Operations for managing products and inventory stock"
)
@RestController
@RequestMapping("/api/v1")
public class ProductController {

    /**
     * Application service used to manage products.
     */
    private final ProductService productService;

    /**
     * Creates the controller with its product service dependency.
     *
     * @param productService service that performs product operations
     */
    public ProductController(ProductService productService) {

        this.productService = productService;
    }

    /**
     * Creates a product in the specified branch.
     *
     * @param branchId identifier of the branch receiving the product
     * @param request validated product name and initial stock
     * @return the created product with HTTP 201 status
     */
    @Operation(
            summary = "Create a product",
            description = "Creates a product in an existing branch."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Product created successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ProductResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid product data",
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
    @PostMapping("/branches/{branchId}/products")
    public ResponseEntity<ProductResponse> createProduct(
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
            @PathVariable @Positive Long branchId,
            @Valid @RequestBody ProductRequest request) {

        ProductResponse response = productService.saveProduct(branchId, request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    /**
     * Deletes a product belonging to the specified branch.
     *
     * @param branchId identifier of the product's branch
     * @param productId identifier of the product to delete
     * @return an empty response with HTTP 204 status
     */
    @Operation(
            summary = "Delete a product",
            description = "Deletes a product belonging to the specified branch."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Product deleted successfully",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid identifier",
                    content = @Content(
                            mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Product not found in the specified branch",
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
    @DeleteMapping("/branches/{branchId}/products/{productId}")
    public ResponseEntity<Void> deleteProduct(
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
            @PathVariable @Positive Long branchId,
            @Parameter(
                    description = "Unique product identifier",
                    example = "1",
                    required = true,
                    schema = @Schema(
                            type = "integer",
                            format = "int64",
                            minimum = "1"
                    )
            )
            @PathVariable @Positive Long productId) {

        productService.deleteProduct(branchId, productId);

        return ResponseEntity.noContent().build();
    }

    /**
     * Replaces the stock quantity for a product.
     *
     * @param id identifier of the product to update
     * @param request validated non-negative stock quantity
     * @return the updated product with HTTP 200 status
     */
    @Operation(
            summary = "Update product stock",
            description = "Replaces the current stock quantity of an existing product."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Product stock updated successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(
                                    implementation = ProductResponse.class
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid stock quantity",
                    content = @Content(
                            mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Product not found",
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
    @PatchMapping("/products/{id}/stock")
    public ResponseEntity<ProductResponse> updateProductStock(
            @Parameter(
                    description = "Unique product identifier",
                    example = "1",
                    required = true,
                    schema = @Schema(
                            type = "integer",
                            format = "int64",
                            minimum = "1"
                    )
            )
            @PathVariable @Positive Long id,
            @Valid @RequestBody StockUpdateRequest request) {

        return ResponseEntity.ok(productService.updateProductStock(id, request));
    }

    /**
     * Updates the name of an existing product.
     *
     * @param id identifier of the product to rename
     * @param request validated replacement product name
     * @return the updated product with HTTP 200 status
     */
    @Operation(
            summary = "Update product name",
            description = "Updates the name of an existing product."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Product name updated successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(
                                    implementation = ProductResponse.class
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid product name",
                    content = @Content(
                            mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Product not found",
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
    @PatchMapping("/products/{id}")
    public ResponseEntity<ProductResponse> updateProductName(
            @Parameter(
                    description = "Unique product identifier",
                    example = "1",
                    required = true,
                    schema = @Schema(
                            type = "integer",
                            format = "int64",
                            minimum = "1"
                    )
            )
            @PathVariable @Positive Long id,
            @Valid @RequestBody ProductNameUpdateRequest request) {

        return ResponseEntity.ok(productService.updateProductName(id, request));
    }

}
