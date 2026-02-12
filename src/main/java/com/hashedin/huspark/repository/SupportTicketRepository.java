package com.hashedin.huspark.repository;

import com.hashedin.huspark.model.SupportTicket;
import com.hashedin.huspark.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SupportTicketRepository extends JpaRepository<SupportTicket, Long> {
    List<SupportTicket> findByCustomer(User customer);
}
