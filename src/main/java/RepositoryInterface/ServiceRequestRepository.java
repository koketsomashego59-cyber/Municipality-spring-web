package RepositoryInterface;

import Model.Data;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * 
 *
 * @author koket
 */
@Repository
public interface ServiceRequestRepository extends JpaRepository<Data, Integer> {
}
