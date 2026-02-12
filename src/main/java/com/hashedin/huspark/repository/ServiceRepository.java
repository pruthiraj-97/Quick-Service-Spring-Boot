package com.hashedin.huspark.repository;

import com.hashedin.huspark.model.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ServiceRepository extends JpaRepository<Service, Long> {
    @Query("SELECT s FROM Service s WHERE LOWER(s.name) LIKE LOWER(CONCAT('%', :query, '%')) " +
            "OR LOWER(s.description) LIKE LOWER(CONCAT('%', :query, '%')) " +
            "OR LOWER(s.category.name) LIKE LOWER(CONCAT('%', :query, '%'))")
    Page<Service> searchServices(String query, Pageable pageable);
}
