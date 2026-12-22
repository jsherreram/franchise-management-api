package co.com.neoris.franchise_management_api.service.impl;

import co.com.neoris.franchise_management_api.dto.request.ProductNameUpdateRequest;
import co.com.neoris.franchise_management_api.dto.request.ProductRequest;
import co.com.neoris.franchise_management_api.dto.request.StockUpdateRequest;
import co.com.neoris.franchise_management_api.dto.response.BranchResponse;
import co.com.neoris.franchise_management_api.dto.response.FranchiseResponse;
import co.com.neoris.franchise_management_api.dto.response.ProductResponse;
import co.com.neoris.franchise_management_api.entity.Branch;
import co.com.neoris.franchise_management_api.entity.Franchise;
import co.com.neoris.franchise_management_api.entity.Product;
import co.com.neoris.franchise_management_api.exception.ResourceNotFoundException;
import co.com.neoris.franchise_management_api.repository.BranchRepository;
import co.com.neoris.franchise_management_api.repository.ProductRepository;
import co.com.neoris.franchise_management_api.service.ProductService;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

/**
 * Transactional implementation of product creation, deletion, and updates.
 */
@Service
public class ProductServiceImpl implements ProductService {

    /**
     * Repository used to persist and load products.
     */
    private final ProductRepository productRepository;

    /**
     * Repository used to load product branches.
     */
    private final BranchRepository branchRepository;

    /**
     * Creates the service with its repositories.
     *
     * @param productRepository repository for product entities
     * @param branchRepository repository for branch entities
     */
    public ProductServiceImpl(ProductRepository productRepository,
                              BranchRepository branchRepository) {
        this.productRepository = productRepository;
        this.branchRepository = branchRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public ProductResponse saveProduct(Long branchId, ProductRequest request) {

        Branch branch = branchRepository.findById(branchId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Branch", branchId
                ));

        Product product = Product.builder()
                .name(request.name())
                .stock(request.stock())
                .branch(branch)
                .build();

        Product savedProduct = productRepository.save(product);

        return mapToResponse(savedProduct);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public void deleteProduct(Long branchId, Long productId) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product", productId
                ));

        if (!product.getBranch().getId().equals(branchId)) {
            throw new ResourceNotFoundException(
                    "Product with ID: " + productId + " was not found in branch with ID: " + branchId + "."
            );
        }

        productRepository.delete(product);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public ProductResponse updateProductStock(Long id, StockUpdateRequest request) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product", id
                ));

        product.setStock(request.stock());

        return mapToResponse(product);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public ProductResponse updateProductName(Long id, ProductNameUpdateRequest request) {

            Product product = productRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Product", id
                    ));

            product.setName(request.name());

            return mapToResponse(product);
    }

    /**
     * Maps a product, its branch, and its franchise to the API response shape.
     *
     * @param product product entity to map
     * @return response containing product and ownership data
     */
    private ProductResponse mapToResponse(Product product) {

        Branch branch = product.getBranch();

        Franchise franchise = branch.getFranchise();

        FranchiseResponse franchiseResponse = new FranchiseResponse(
                        franchise.getId(),
                        franchise.getName()
                );

        BranchResponse branchResponse = new BranchResponse(
                        branch.getId(),
                        branch.getName(),
                        franchiseResponse
                );

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getStock(),
                branchResponse
        );
    }

}
