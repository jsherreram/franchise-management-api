package co.com.neoris.franchise_management_api.repository;

import co.com.neoris.franchise_management_api.dto.response.MaxStockProductResponse;
import co.com.neoris.franchise_management_api.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * Persistence operations and franchise stock queries for product entities.
 */
public interface ProductRepository extends JpaRepository<Product, Long> {

    /**
     * Finds every product tied for maximum stock in each branch of a franchise.
     * The result is ordered by branch and product identifiers.
     *
     * @param franchiseId identifier of the franchise to inspect
     * @return all products tied for the highest stock in their respective branches
     */
    @Query("""
    SELECT new co.com.neoris.franchise_management_api.dto.response.MaxStockProductResponse(
        b.id,
        b.name,
        p.id,
        p.name,
        p.stock
    )
    FROM Product p
    JOIN p.branch b
    JOIN b.franchise f
    WHERE f.id = :franchiseId
    AND p.stock = (
        SELECT MAX(p2.stock)
        FROM Product p2
        WHERE p2.branch.id = b.id
    )
    ORDER BY b.id, p.id
    """)
    List<MaxStockProductResponse> findMaxStockProductsByFranchise(@Param("franchiseId") Long franchiseId);

}
