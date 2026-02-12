package com.hashedin.huspark.repository;

import com.hashedin.huspark.model.Booking;
import com.hashedin.huspark.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    Page<Booking> findByCustomer(User customer, Pageable pageable);
}
