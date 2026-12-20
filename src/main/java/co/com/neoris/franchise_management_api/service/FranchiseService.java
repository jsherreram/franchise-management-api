package co.com.neoris.franchise_management_api.service;

import co.com.neoris.franchise_management_api.dto.request.FranchiseRequest;
import co.com.neoris.franchise_management_api.dto.response.FranchiseResponse;

public interface FranchiseService {

    FranchiseResponse saveFranchise(FranchiseRequest request);

    FranchiseResponse updateFranchiseName(Long id, FranchiseRequest request);

}
