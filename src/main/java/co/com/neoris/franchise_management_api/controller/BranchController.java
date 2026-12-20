package co.com.neoris.franchise_management_api.controller;

import co.com.neoris.franchise_management_api.dto.request.BranchRequest;
import co.com.neoris.franchise_management_api.dto.response.BranchResponse;
import co.com.neoris.franchise_management_api.service.BranchService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class BranchController {

    private final BranchService branchService;

    public BranchController(BranchService branchService) {
        this.branchService = branchService;
    }

    @PostMapping("/franchises/{franchiseId}/branches")
    public ResponseEntity<BranchResponse> createBranch(
            @PathVariable Long franchiseId,
            @Valid @RequestBody BranchRequest request) {

        BranchResponse response = branchService.saveBranch(franchiseId, request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PatchMapping("/branches/{id}")
    public ResponseEntity<BranchResponse> updateBranchName(
            @PathVariable Long id,
            @Valid @RequestBody BranchRequest request) {

        BranchResponse response = branchService.updateBranchName(id, request);

        return ResponseEntity.ok(response);
    }

}
