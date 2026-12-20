package co.com.neoris.franchise_management_api.service.impl;

import co.com.neoris.franchise_management_api.dto.request.FranchiseRequest;
import co.com.neoris.franchise_management_api.dto.response.FranchiseResponse;
import co.com.neoris.franchise_management_api.entity.Franchise;
import co.com.neoris.franchise_management_api.exception.ResourceNotFoundException;
import co.com.neoris.franchise_management_api.repository.FranchiseRepository;
import co.com.neoris.franchise_management_api.service.FranchiseService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class FranchiseServiceImpl implements FranchiseService {

    private final FranchiseRepository franchiseRepository;

    public FranchiseServiceImpl(FranchiseRepository franchiseRepository) {
        this.franchiseRepository = franchiseRepository;
    }

    @Override
    @Transactional
    public FranchiseResponse saveFranchise(FranchiseRequest request) {

        Franchise franchise = Franchise.builder()
                .name(request.name())
                .build();

        Franchise savedFranchise = franchiseRepository.save(franchise);

        return new FranchiseResponse(
                savedFranchise.getId(),
                savedFranchise.getName()
        );

    }

    @Override
    @Transactional
    public FranchiseResponse updateFranchiseName(Long id, FranchiseRequest request) {

        Franchise franchise = franchiseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Franchise not found with id: " + id));

        franchise.setName(request.name());

        return new FranchiseResponse(
                franchise.getId(),
                franchise.getName()
        );
    }

}
