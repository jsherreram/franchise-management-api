package co.com.neoris.franchise_management_api.service.impl;

import co.com.neoris.franchise_management_api.dto.request.BranchRequest;
import co.com.neoris.franchise_management_api.dto.response.BranchResponse;
import co.com.neoris.franchise_management_api.dto.response.FranchiseResponse;
import co.com.neoris.franchise_management_api.entity.Branch;
import co.com.neoris.franchise_management_api.entity.Franchise;
import co.com.neoris.franchise_management_api.exception.ResourceNotFoundException;
import co.com.neoris.franchise_management_api.repository.BranchRepository;
import co.com.neoris.franchise_management_api.repository.FranchiseRepository;
import co.com.neoris.franchise_management_api.service.BranchService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class BranchServiceImpl implements BranchService {

    private final BranchRepository branchRepository;

    private final FranchiseRepository franchiseRepository;

    public BranchServiceImpl(BranchRepository branchRepository, FranchiseRepository franchiseRepository) {
        this.branchRepository = branchRepository;
        this.franchiseRepository = franchiseRepository;
    }

    @Override
    @Transactional
    public BranchResponse saveBranch(Long franchiseId, BranchRequest request) {

        Franchise franchise = franchiseRepository.findById(franchiseId)
                .orElseThrow(() -> new ResourceNotFoundException("Franchise not found with id: " + franchiseId));

        Branch branch = Branch.builder()
                .name(request.name())
                .franchise(franchise)
                .build();

        Branch savedBranch = branchRepository.save(branch);

        return mapToResponse(savedBranch);
    }

    @Override
    @Transactional
    public BranchResponse updateBranchName(Long id, BranchRequest request) {

        Branch branch = branchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Branch not found with id: " + id));

        branch.setName(request.name());

        return mapToResponse(branch);

    }

    private BranchResponse mapToResponse(Branch branch) {

        Franchise franchise = branch.getFranchise();

        return new BranchResponse(
                branch.getId(),
                branch.getName(),
                new FranchiseResponse(
                        franchise.getId(),
                        franchise.getName()
                )
        );
    }

}
