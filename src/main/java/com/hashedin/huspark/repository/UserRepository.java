package com.hashedin.huspark.repository;

import com.hashedin.huspark.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByPhone(String phone);

    Optional<User> findByFullName(String fullName);

    boolean existsByPhone(String phone);

    boolean existsByFullName(String fullName);

    boolean existsByEmail(String email);
}
