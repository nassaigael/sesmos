package com.sesmos.hff.repository;

import com.sesmos.hff.entity.User;
import com.sesmos.hff.entity.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, String> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    List<User> findByRole(Role role);

    List<User> findByAccountNonLocked(boolean accountNonLocked);

    Optional<User> findByName(String name);

    @Query("SELECT u FROM User u WHERE u.createdAt BETWEEN :startDate AND :endDate")
    List<User> findUsersCreatedBetween(@Param("startDate") LocalDateTime startDate,
                                       @Param("endDate") LocalDateTime endDate);

    @Modifying
    @Transactional
    @Query("UPDATE User u SET u.failedAttempts = :attempts WHERE u.email = :email")
    void updateFailedAttempts(@Param("email") String email, @Param("attempts") int attempts);

    @Modifying
    @Transactional
    @Query("UPDATE User u SET u.accountNonLocked = :nonLocked, u.lockTime = :lockTime WHERE u.email = :email")
    void updateLockStatus(@Param("email") String email,
                          @Param("nonLocked") boolean nonLocked,
                          @Param("lockTime") LocalDateTime lockTime);

    @Query("SELECT COUNT(u) FROM User u WHERE u.role = :role")
    long countByRole(@Param("role") Role role);
}