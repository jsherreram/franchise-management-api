package co.com.neoris.franchise_management_api.repository;

import co.com.neoris.franchise_management_api.entity.Franchise;
import org.springframework.data.repository.CrudRepository;

/**
 * Persistence operations for franchise entities.
 */
public interface FranchiseRepository extends CrudRepository<Franchise, Long> {

}
