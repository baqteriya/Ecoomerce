package com.ecommerce.repository;

import com.ecommerce.entity.app_user;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<app_user, Long> {

    // This is the required method.
    // Spring Data JPA will automatically create the query for you based on the method name.
    Optional<app_user> findByEmail(String email);

}