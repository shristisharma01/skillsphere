package com.skillsphere.skillsphere.repository;

import com.skillsphere.skillsphere.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import com.skillsphere.skillsphere.model.Role;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByRole(Role role);
    Optional<User> findByEmail(String email);
}

