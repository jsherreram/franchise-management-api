package co.com.neoris.franchise_management_api.repository;

import co.com.neoris.franchise_management_api.entity.Franchise;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FranchiseRepository extends JpaRepository<Franchise, Long> {

}
