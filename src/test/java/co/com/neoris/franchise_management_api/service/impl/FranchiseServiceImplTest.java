package co.com.neoris.franchise_management_api.service.impl;

import co.com.neoris.franchise_management_api.dto.request.FranchiseRequest;
import co.com.neoris.franchise_management_api.dto.response.FranchiseResponse;
import co.com.neoris.franchise_management_api.dto.response.MaxStockProductResponse;
import co.com.neoris.franchise_management_api.entity.Franchise;
import co.com.neoris.franchise_management_api.exception.ResourceNotFoundException;
import co.com.neoris.franchise_management_api.repository.FranchiseRepository;
import co.com.neoris.franchise_management_api.repository.ProductRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FranchiseServiceImplTest {

    @Mock
    private FranchiseRepository franchiseRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private FranchiseServiceImpl franchiseService;

    private Franchise franchise;

    @BeforeEach
    void setUp() {
        franchise = Franchise.builder()
                .id(1L)
                .name("McDonalds")
                .build();
    }

    @Test
    void saveFranchise_shouldCreateFranchiseSuccessfully() {

        // Arrange
        FranchiseRequest request =
                new FranchiseRequest("McDonalds");

        when(franchiseRepository.save(any(Franchise.class)))
                .thenReturn(franchise);

        ArgumentCaptor<Franchise> captor =
                ArgumentCaptor.forClass(Franchise.class);

        // Act
        FranchiseResponse response =
                franchiseService.saveFranchise(request);

        // Assert
        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("McDonalds", response.name());

        verify(franchiseRepository).save(captor.capture());

        Franchise savedEntity = captor.getValue();

        assertEquals("McDonalds", savedEntity.getName());
        assertNull(savedEntity.getId());

        verifyNoMoreInteractions(franchiseRepository);
        verifyNoInteractions(productRepository);
    }

    @Test
    void updateFranchiseName_shouldUpdateSuccessfully() {

        // Arrange
        Long franchiseId = 1L;

        FranchiseRequest request =
                new FranchiseRequest("McDonalds Colombia");

        when(franchiseRepository.findById(franchiseId))
                .thenReturn(Optional.of(franchise));

        // Act
        FranchiseResponse response =
                franchiseService.updateFranchiseName(
                        franchiseId, request);

        // Assert
        assertNotNull(response);
        assertEquals(franchiseId, response.id());
        assertEquals("McDonalds Colombia", response.name());

        assertEquals(
                "McDonalds Colombia",
                franchise.getName()
        );

        verify(franchiseRepository).findById(franchiseId);
        verifyNoMoreInteractions(franchiseRepository);
        verifyNoInteractions(productRepository);
    }

    @Test
    void updateFranchiseName_shouldThrowException_whenFranchiseNotFound() {

        // Arrange
        Long franchiseId = 999L;

        FranchiseRequest request =
                new FranchiseRequest("New Franchise");

        when(franchiseRepository.findById(franchiseId))
                .thenReturn(Optional.empty());

        // Act
        ResourceNotFoundException exception =
                assertThrows(
                        ResourceNotFoundException.class,
                        () -> franchiseService.updateFranchiseName(
                                franchiseId, request)
                );

        // Assert
        assertEquals(
                "Franchise not found with id: 999",
                exception.getMessage()
        );

        verify(franchiseRepository).findById(franchiseId);
        verifyNoMoreInteractions(franchiseRepository);
        verifyNoInteractions(productRepository);
    }

    @Test
    void getProductsWithMaxStock_shouldReturnProductsSuccessfully() {

        // Arrange
        Long franchiseId = 1L;

        List<MaxStockProductResponse> expectedProducts = List.of(
                new MaxStockProductResponse(
                        1L,
                        "Bogota North Branch",
                        3L,
                        "French Fries",
                        200
                ),
                new MaxStockProductResponse(
                        2L,
                        "McDonalds Bogota Norte",
                        6L,
                        "Coca Cola",
                        250
                )
        );

        when(franchiseRepository.existsById(franchiseId))
                .thenReturn(true);

        when(productRepository.findMaxStockProductsByFranchise(franchiseId))
                .thenReturn(expectedProducts);

        // Act
        List<MaxStockProductResponse> response =
                franchiseService.getProductsWithMaxStock(franchiseId);

        // Assert
        assertNotNull(response);
        assertEquals(2, response.size());
        assertEquals(expectedProducts, response);

        assertEquals("French Fries", response.get(0).productName());
        assertEquals(200, response.get(0).stock());

        assertEquals("Coca Cola", response.get(1).productName());
        assertEquals(250, response.get(1).stock());

        verify(franchiseRepository).existsById(franchiseId);

        verify(productRepository)
                .findMaxStockProductsByFranchise(franchiseId);

        verifyNoMoreInteractions(
                franchiseRepository,
                productRepository
        );
    }

    @Test
    void getProductsWithMaxStock_shouldReturnEmptyList_whenNoProductsExist() {

        // Arrange
        Long franchiseId = 1L;

        when(franchiseRepository.existsById(franchiseId))
                .thenReturn(true);

        when(productRepository.findMaxStockProductsByFranchise(franchiseId))
                .thenReturn(List.of());

        // Act
        List<MaxStockProductResponse> response =
                franchiseService.getProductsWithMaxStock(franchiseId);

        // Assert
        assertNotNull(response);
        assertTrue(response.isEmpty());

        verify(franchiseRepository).existsById(franchiseId);

        verify(productRepository)
                .findMaxStockProductsByFranchise(franchiseId);

        verifyNoMoreInteractions(
                franchiseRepository,
                productRepository
        );
    }

    @Test
    void getProductsWithMaxStock_shouldThrowException_whenFranchiseNotFound() {

        // Arrange
        Long franchiseId = 999L;

        when(franchiseRepository.existsById(franchiseId))
                .thenReturn(false);

        // Act
        ResourceNotFoundException exception =
                assertThrows(
                        ResourceNotFoundException.class,
                        () -> franchiseService.getProductsWithMaxStock(
                                franchiseId)
                );

        // Assert
        assertEquals(
                "Franchise not found with id: 999",
                exception.getMessage()
        );

        verify(franchiseRepository).existsById(franchiseId);

        verifyNoInteractions(productRepository);
        verifyNoMoreInteractions(franchiseRepository);
    }

}
