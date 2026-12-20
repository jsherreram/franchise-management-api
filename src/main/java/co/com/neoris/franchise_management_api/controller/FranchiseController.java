package co.com.neoris.franchise_management_api.controller;

import co.com.neoris.franchise_management_api.dto.request.FranchiseRequest;
import co.com.neoris.franchise_management_api.dto.response.FranchiseResponse;
import co.com.neoris.franchise_management_api.service.FranchiseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/franchises")
public class FranchiseController {

    private final FranchiseService franchiseService;

    public FranchiseController(FranchiseService franchiseService) {
        this.franchiseService = franchiseService;
    }

    @PostMapping()
    public ResponseEntity<FranchiseResponse> createFranchise(
            @Valid @RequestBody FranchiseRequest request) {

        FranchiseResponse response = franchiseService.saveFranchise(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<FranchiseResponse> updateFranchiseName(
            @PathVariable Long id,
            @Valid @RequestBody FranchiseRequest request) {

        FranchiseResponse response = franchiseService.updateFranchiseName(id, request);

        return ResponseEntity.ok(response);
    }

}
