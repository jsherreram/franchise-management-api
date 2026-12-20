package co.com.neoris.franchise_management_api.service.impl;

import co.com.neoris.franchise_management_api.dto.request.ProductNameUpdateRequest;
import co.com.neoris.franchise_management_api.dto.request.ProductRequest;
import co.com.neoris.franchise_management_api.dto.request.StockUpdateRequest;
import co.com.neoris.franchise_management_api.dto.response.ProductResponse;
import co.com.neoris.franchise_management_api.entity.Branch;
import co.com.neoris.franchise_management_api.entity.Franchise;
import co.com.neoris.franchise_management_api.entity.Product;
import co.com.neoris.franchise_management_api.exception.ResourceNotFoundException;
import co.com.neoris.franchise_management_api.repository.BranchRepository;
import co.com.neoris.franchise_management_api.repository.ProductRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private BranchRepository branchRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    private Franchise franchise;
    private Branch branch;
    private Product product;

    @BeforeEach
    void setUp() {

        franchise = Franchise.builder()
                .id(1L)
                .name("McDonalds Colombia")
                .build();

        branch = Branch.builder()
                .id(1L)
                .name("Bogota North Branch")
                .franchise(franchise)
                .build();

        product = Product.builder()
                .id(1L)
                .name("Big Mac")
                .stock(150)
                .branch(branch)
                .build();
    }

    @Test
    void saveProduct_shouldCreateProductSuccessfully() {

        // Arrange
        Long branchId = 1L;
        ProductRequest request = new ProductRequest("Big Mac", 150);

        when(branchRepository.findById(branchId))
                .thenReturn(Optional.of(branch));

        when(productRepository.save(any(Product.class)))
                .thenReturn(product);

        ArgumentCaptor<Product> captor =
                ArgumentCaptor.forClass(Product.class);

        // Act
        ProductResponse response =
                productService.saveProduct(branchId, request);

        // Assert
        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("Big Mac", response.name());
        assertEquals(150, response.stock());

        assertNotNull(response.branch());
        assertEquals(1L, response.branch().id());
        assertEquals("Bogota North Branch", response.branch().name());

        assertNotNull(response.branch().franchise());
        assertEquals(1L, response.branch().franchise().id());
        assertEquals(
                "McDonalds Colombia",
                response.branch().franchise().name()
        );

        verify(branchRepository).findById(branchId);
        verify(productRepository).save(captor.capture());

        Product savedEntity = captor.getValue();

        assertNull(savedEntity.getId());
        assertEquals("Big Mac", savedEntity.getName());
        assertEquals(150, savedEntity.getStock());
        assertSame(branch, savedEntity.getBranch());

        verifyNoMoreInteractions(branchRepository, productRepository);
    }

    @Test
    void saveProduct_shouldThrowException_whenBranchNotFound() {

        // Arrange
        Long branchId = 999L;
        ProductRequest request = new ProductRequest("Big Mac", 150);

        when(branchRepository.findById(branchId))
                .thenReturn(Optional.empty());

        // Act
        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> productService.saveProduct(branchId, request)
        );

        // Assert
        assertEquals(
                "Branch not found with id: 999",
                exception.getMessage()
        );

        verify(branchRepository).findById(branchId);
        verifyNoInteractions(productRepository);
        verifyNoMoreInteractions(branchRepository);
    }

    @Test
    void deleteProduct_shouldDeleteSuccessfully() {

        // Arrange
        Long branchId = 1L;
        Long productId = 1L;

        when(productRepository.findById(productId))
                .thenReturn(Optional.of(product));

        // Act
        productService.deleteProduct(branchId, productId);

        // Assert
        verify(productRepository).findById(productId);
        verify(productRepository).delete(product);

        verifyNoMoreInteractions(productRepository);
        verifyNoInteractions(branchRepository);
    }

    @Test
    void deleteProduct_shouldThrowException_whenProductNotFound() {

        // Arrange
        Long branchId = 1L;
        Long productId = 999L;

        when(productRepository.findById(productId))
                .thenReturn(Optional.empty());

        // Act
        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> productService.deleteProduct(branchId, productId)
        );

        // Assert
        assertEquals(
                "Product not found with id: 999",
                exception.getMessage()
        );

        verify(productRepository).findById(productId);
        verify(productRepository, never()).delete(any(Product.class));
        verifyNoMoreInteractions(productRepository);
        verifyNoInteractions(branchRepository);
    }

    @Test
    void deleteProduct_shouldThrowException_whenProductBelongsToAnotherBranch() {

        // Arrange
        Long requestedBranchId = 2L;
        Long productId = 1L;

        when(productRepository.findById(productId))
                .thenReturn(Optional.of(product));

        // Act
        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> productService.deleteProduct(
                        requestedBranchId, productId)
        );

        // Assert
        assertEquals(
                "Product not found in branch: 2",
                exception.getMessage()
        );

        verify(productRepository).findById(productId);
        verify(productRepository, never()).delete(any(Product.class));
        verifyNoMoreInteractions(productRepository);
        verifyNoInteractions(branchRepository);
    }

    @Test
    void updateProductStock_shouldUpdateSuccessfully() {

        // Arrange
        Long productId = 1L;
        StockUpdateRequest request = new StockUpdateRequest(250);

        when(productRepository.findById(productId))
                .thenReturn(Optional.of(product));

        // Act
        ProductResponse response =
                productService.updateProductStock(productId, request);

        // Assert
        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("Big Mac", response.name());
        assertEquals(250, response.stock());

        assertEquals(250, product.getStock());

        assertNotNull(response.branch());
        assertEquals(1L, response.branch().id());
        assertEquals(1L, response.branch().franchise().id());

        verify(productRepository).findById(productId);
        verifyNoMoreInteractions(productRepository);
        verifyNoInteractions(branchRepository);
    }

    @Test
    void updateProductStock_shouldThrowException_whenProductNotFound() {

        // Arrange
        Long productId = 999L;
        StockUpdateRequest request = new StockUpdateRequest(250);

        when(productRepository.findById(productId))
                .thenReturn(Optional.empty());

        // Act
        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> productService.updateProductStock(productId, request)
        );

        // Assert
        assertEquals(
                "Product not found with id: 999",
                exception.getMessage()
        );

        verify(productRepository).findById(productId);
        verifyNoMoreInteractions(productRepository);
        verifyNoInteractions(branchRepository);
    }

    @Test
    void updateProductName_shouldUpdateSuccessfully() {

        // Arrange
        Long productId = 1L;
        ProductNameUpdateRequest request =
                new ProductNameUpdateRequest("Big Mac Special");

        when(productRepository.findById(productId))
                .thenReturn(Optional.of(product));

        // Act
        ProductResponse response =
                productService.updateProductName(productId, request);

        // Assert
        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("Big Mac Special", response.name());
        assertEquals(150, response.stock());

        assertEquals("Big Mac Special", product.getName());

        assertNotNull(response.branch());
        assertEquals(1L, response.branch().id());
        assertEquals(
                "McDonalds Colombia",
                response.branch().franchise().name()
        );

        verify(productRepository).findById(productId);
        verifyNoMoreInteractions(productRepository);
        verifyNoInteractions(branchRepository);
    }

    @Test
    void updateProductName_shouldThrowException_whenProductNotFound() {

        // Arrange
        Long productId = 999L;
        ProductNameUpdateRequest request =
                new ProductNameUpdateRequest("Big Mac Special");

        when(productRepository.findById(productId))
                .thenReturn(Optional.empty());

        // Act
        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> productService.updateProductName(productId, request)
        );

        // Assert
        assertEquals(
                "Product not found with id: 999",
                exception.getMessage()
        );

        verify(productRepository).findById(productId);
        verifyNoMoreInteractions(productRepository);
        verifyNoInteractions(branchRepository);
    }

}
