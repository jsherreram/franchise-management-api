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
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

/**
 * Transactional implementation of branch creation and name updates.
 */
@Service
public class BranchServiceImpl implements BranchService {

    /**
     * Repository used to persist and load branches.
     */
    private final BranchRepository branchRepository;

    /**
     * Repository used to load parent franchises.
     */
    private final FranchiseRepository franchiseRepository;

    /**
     * Creates the service with its repositories.
     *
     * @param branchRepository repository for branch entities
     * @param franchiseRepository repository for franchise entities
     */
    public BranchServiceImpl(BranchRepository branchRepository,
                             FranchiseRepository franchiseRepository) {
        this.branchRepository = branchRepository;
        this.franchiseRepository = franchiseRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public BranchResponse saveBranch(Long franchiseId, BranchRequest request) {

        Franchise franchise = franchiseRepository.findById(franchiseId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Franchise", franchiseId
                ));

        Branch branch = Branch.builder()
                .name(request.name())
                .franchise(franchise)
                .build();

        Branch savedBranch = branchRepository.save(branch);

        return mapToResponse(savedBranch);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public BranchResponse updateBranchName(Long id, BranchRequest request) {

        Branch branch = branchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Branch", id
                ));

        branch.setName(request.name());

        return mapToResponse(branch);

    }

    /**
     * Maps a branch and its parent franchise to the API response shape.
     *
     * @param branch branch entity to map
     * @return response containing branch and franchise data
     */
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
