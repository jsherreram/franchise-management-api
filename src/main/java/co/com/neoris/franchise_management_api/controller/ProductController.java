package co.com.neoris.franchise_management_api.controller;

import co.com.neoris.franchise_management_api.dto.request.ProductNameUpdateRequest;
import co.com.neoris.franchise_management_api.dto.request.ProductRequest;
import co.com.neoris.franchise_management_api.dto.request.StockUpdateRequest;
import co.com.neoris.franchise_management_api.dto.response.ProductResponse;
import co.com.neoris.franchise_management_api.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Provides HTTP endpoints for managing branch products and stock.
 */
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
    @PostMapping("/branches/{branchId}/products")
    public ResponseEntity<ProductResponse> createProduct(
            @PathVariable Long branchId,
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
    @DeleteMapping("/branches/{branchId}/products/{productId}")
    public ResponseEntity<Void> deleteProduct(
            @PathVariable Long branchId,
            @PathVariable Long productId) {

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
    @PatchMapping("/products/{id}/stock")
    public ResponseEntity<ProductResponse> updateProductStock(
            @PathVariable Long id,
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
    @PatchMapping("/products/{id}")
    public ResponseEntity<ProductResponse> updateProductName(
            @PathVariable Long id,
            @Valid @RequestBody ProductNameUpdateRequest request) {

        return ResponseEntity.ok(productService.updateProductName(id, request));
    }

}
