package co.com.neoris.franchise_management_api.service;

import co.com.neoris.franchise_management_api.dto.request.BranchRequest;
import co.com.neoris.franchise_management_api.dto.response.BranchResponse;

public interface BranchService {

    BranchResponse saveBranch(Long franchiseId, BranchRequest request);

    BranchResponse updateBranchName(Long id, BranchRequest request);

}
