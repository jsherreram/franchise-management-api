package co.com.neoris.franchise_management_api.controller;

import co.com.neoris.franchise_management_api.dto.request.FranchiseRequest;
import co.com.neoris.franchise_management_api.dto.response.FranchiseResponse;
import co.com.neoris.franchise_management_api.dto.response.MaxStockProductResponse;
import co.com.neoris.franchise_management_api.service.FranchiseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Provides HTTP endpoints for creating and renaming franchises.
 */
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
    @PostMapping()
    public ResponseEntity<FranchiseResponse> createFranchise(
            @Valid @RequestBody FranchiseRequest request) {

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
    @PatchMapping("/{id}")
    public ResponseEntity<FranchiseResponse> updateFranchiseName(
            @PathVariable Long id,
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
    @GetMapping("/{id}/products/max-stock")
    public ResponseEntity<List<MaxStockProductResponse>> getProductsWithMaxStock(
            @PathVariable Long id) {

        List<MaxStockProductResponse> response = franchiseService.getProductsWithMaxStock(id);

        return ResponseEntity.ok(response);
    }

}
