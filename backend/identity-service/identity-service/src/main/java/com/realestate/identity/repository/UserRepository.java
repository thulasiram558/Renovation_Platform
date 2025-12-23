package com.realestate.identity.repository;

import jakarta.persistence.*;

import com.realestate.identity.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
