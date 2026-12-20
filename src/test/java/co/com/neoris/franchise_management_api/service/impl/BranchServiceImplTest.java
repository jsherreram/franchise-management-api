package co.com.neoris.franchise_management_api.service.impl;

import co.com.neoris.franchise_management_api.dto.request.BranchRequest;
import co.com.neoris.franchise_management_api.dto.response.BranchResponse;
import co.com.neoris.franchise_management_api.entity.Branch;
import co.com.neoris.franchise_management_api.entity.Franchise;
import co.com.neoris.franchise_management_api.exception.ResourceNotFoundException;
import co.com.neoris.franchise_management_api.repository.BranchRepository;
import co.com.neoris.franchise_management_api.repository.FranchiseRepository;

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
class BranchServiceImplTest {

    @Mock
    private BranchRepository branchRepository;

    @Mock
    private FranchiseRepository franchiseRepository;

    @InjectMocks
    private BranchServiceImpl branchService;

    private Franchise franchise;
    private Branch branch;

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
    }

    @Test
    void saveBranch_shouldCreateBranchSuccessfully() {

        // Arrange
        Long franchiseId = 1L;

        BranchRequest request =
                new BranchRequest("Bogota North Branch");

        when(franchiseRepository.findById(franchiseId))
                .thenReturn(Optional.of(franchise));

        when(branchRepository.save(any(Branch.class)))
                .thenReturn(branch);

        ArgumentCaptor<Branch> captor =
                ArgumentCaptor.forClass(Branch.class);

        // Act
        BranchResponse response =
                branchService.saveBranch(franchiseId, request);

        // Assert
        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("Bogota North Branch", response.name());

        assertNotNull(response.franchise());
        assertEquals(1L, response.franchise().id());
        assertEquals(
                "McDonalds Colombia",
                response.franchise().name()
        );

        verify(franchiseRepository).findById(franchiseId);
        verify(branchRepository).save(captor.capture());

        Branch savedEntity = captor.getValue();

        assertEquals("Bogota North Branch", savedEntity.getName());
        assertEquals(franchise, savedEntity.getFranchise());
        assertNull(savedEntity.getId());

        verifyNoMoreInteractions(
                franchiseRepository,
                branchRepository
        );
    }

    @Test
    void saveBranch_shouldThrowException_whenFranchiseNotFound() {

        // Arrange
        Long franchiseId = 999L;

        BranchRequest request =
                new BranchRequest("New Branch");

        when(franchiseRepository.findById(franchiseId))
                .thenReturn(Optional.empty());

        // Act
        ResourceNotFoundException exception =
                assertThrows(
                        ResourceNotFoundException.class,
                        () -> branchService.saveBranch(
                                franchiseId, request)
                );

        // Assert
        assertEquals(
                "Franchise not found with id: 999",
                exception.getMessage()
        );

        verify(franchiseRepository).findById(franchiseId);
        verifyNoInteractions(branchRepository);
        verifyNoMoreInteractions(franchiseRepository);
    }

    @Test
    void updateBranchName_shouldUpdateSuccessfully() {

        // Arrange
        Long branchId = 1L;

        BranchRequest request =
                new BranchRequest("Bogota Fontibon Branch");

        when(branchRepository.findById(branchId))
                .thenReturn(Optional.of(branch));

        // Act
        BranchResponse response =
                branchService.updateBranchName(branchId, request);

        // Assert
        assertNotNull(response);
        assertEquals(branchId, response.id());
        assertEquals("Bogota Fontibon Branch", response.name());

        assertEquals(
                "Bogota Fontibon Branch",
                branch.getName()
        );

        assertNotNull(response.franchise());
        assertEquals(1L, response.franchise().id());
        assertEquals(
                "McDonalds Colombia",
                response.franchise().name()
        );

        verify(branchRepository).findById(branchId);

        verifyNoMoreInteractions(branchRepository);
        verifyNoInteractions(franchiseRepository);
    }

    @Test
    void updateBranchName_shouldThrowException_whenBranchNotFound() {

        // Arrange
        Long branchId = 999L;

        BranchRequest request =
                new BranchRequest("Updated Branch");

        when(branchRepository.findById(branchId))
                .thenReturn(Optional.empty());

        // Act
        ResourceNotFoundException exception =
                assertThrows(
                        ResourceNotFoundException.class,
                        () -> branchService.updateBranchName(
                                branchId, request)
                );

        // Assert
        assertEquals(
                "Branch not found with id: 999",
                exception.getMessage()
        );

        verify(branchRepository).findById(branchId);

        verifyNoMoreInteractions(branchRepository);
        verifyNoInteractions(franchiseRepository);
    }

}
