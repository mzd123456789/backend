package com.agrofores.paltform.user.repository;

import com.agrofores.paltform.user.model.data.UserRole;
import com.agrofores.paltform.user.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

    Optional<User> findByEmail(String email);
    Optional<User> findByEmailAndPassword(String email, String password);

    List<User> findAllByUserRole(UserRole role);
    boolean existsByEmail(String email);
}
