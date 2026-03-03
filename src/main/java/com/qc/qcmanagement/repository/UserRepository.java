package com.qc.qcmanagement.repository;

import com.qc.qcmanagement.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Spring Data JPA will automatically implement this query
    User findByUsername(String username);
}
