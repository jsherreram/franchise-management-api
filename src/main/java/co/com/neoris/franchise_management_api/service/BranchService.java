package co.com.neoris.franchise_management_api.service;

import co.com.neoris.franchise_management_api.dto.request.BranchRequest;
import co.com.neoris.franchise_management_api.dto.response.BranchResponse;

/**
 * Operations for creating and renaming franchise branches.
 */
public interface BranchService {

    /**
     * Creates a branch belonging to the specified franchise.
     *
     * @param franchiseId identifier of the parent franchise
     * @param request branch name to save
     * @return the saved branch response
     * @throws co.com.neoris.franchise_management_api.exception.ResourceNotFoundException if the franchise does not exist
     */
    BranchResponse saveBranch(Long franchiseId, BranchRequest request);

    /**
     * Changes the name of an existing branch.
     *
     * @param id identifier of the branch to update
     * @param request replacement branch name
     * @return the updated branch response
     * @throws co.com.neoris.franchise_management_api.exception.ResourceNotFoundException if the branch does not exist
     */
    BranchResponse updateBranchName(Long id, BranchRequest request);

}
