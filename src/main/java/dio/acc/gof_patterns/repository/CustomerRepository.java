package dio.acc.gof_patterns.repository;

import dio.acc.gof_patterns.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> { }

