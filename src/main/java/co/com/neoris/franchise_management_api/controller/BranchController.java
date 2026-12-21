package co.com.neoris.franchise_management_api.controller;

import co.com.neoris.franchise_management_api.dto.request.BranchRequest;
import co.com.neoris.franchise_management_api.dto.response.BranchResponse;
import co.com.neoris.franchise_management_api.service.BranchService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Provides HTTP endpoints for creating and renaming franchise branches.
 */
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
    @PostMapping("/franchises/{franchiseId}/branches")
    public ResponseEntity<BranchResponse> createBranch(
            @PathVariable Long franchiseId,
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
    @PatchMapping("/branches/{id}")
    public ResponseEntity<BranchResponse> updateBranchName(
            @PathVariable Long id,
            @Valid @RequestBody BranchRequest request) {

        BranchResponse response = branchService.updateBranchName(id, request);

        return ResponseEntity.ok(response);
    }

}
