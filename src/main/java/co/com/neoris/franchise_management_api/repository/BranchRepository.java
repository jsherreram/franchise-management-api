package co.com.neoris.franchise_management_api.repository;

import co.com.neoris.franchise_management_api.entity.Branch;
import org.springframework.data.repository.CrudRepository;

/**
 * Persistence operations for branch entities.
 */
public interface BranchRepository extends CrudRepository<Branch, Long> {

}
