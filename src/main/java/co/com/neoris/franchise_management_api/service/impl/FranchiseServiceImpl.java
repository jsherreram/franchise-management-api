package co.com.neoris.franchise_management_api.service.impl;

import co.com.neoris.franchise_management_api.dto.request.FranchiseRequest;
import co.com.neoris.franchise_management_api.dto.response.FranchiseResponse;
import co.com.neoris.franchise_management_api.dto.response.MaxStockProductResponse;
import co.com.neoris.franchise_management_api.entity.Franchise;
import co.com.neoris.franchise_management_api.exception.ResourceNotFoundException;
import co.com.neoris.franchise_management_api.repository.FranchiseRepository;
import co.com.neoris.franchise_management_api.repository.ProductRepository;
import co.com.neoris.franchise_management_api.service.FranchiseService;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Transactional implementation of franchise creation and name updates.
 */
@Service
public class FranchiseServiceImpl implements FranchiseService {

    /**
     * Repository used to persist and load franchises.
     */
    private final FranchiseRepository franchiseRepository;

    /**
     * Repository used to load franchise products.
     */
    private final ProductRepository productRepository;

    /**
     * Creates the service with its repository.
     *
     * @param franchiseRepository repository for franchise entities
     * @param productRepository repository for product entities
     */
    public FranchiseServiceImpl(FranchiseRepository franchiseRepository,
                                ProductRepository productRepository) {
        this.franchiseRepository = franchiseRepository;
        this.productRepository = productRepository;
    }

    /**
     * {@inheritDoc}
     */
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

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public FranchiseResponse updateFranchiseName(Long id, FranchiseRequest request) {

        Franchise franchise = franchiseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Franchise", id
                ));

        franchise.setName(request.name());

        return new FranchiseResponse(
                franchise.getId(),
                franchise.getName()
        );
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public List<MaxStockProductResponse> getProductsWithMaxStock(Long franchiseId) {

        if (!franchiseRepository.existsById(franchiseId)) {
            throw new ResourceNotFoundException(
                    "Franchise", franchiseId
            );
        }

        return productRepository.findMaxStockProductsByFranchise(franchiseId);
    }

}
