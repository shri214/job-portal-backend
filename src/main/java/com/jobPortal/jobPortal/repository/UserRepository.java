package com.jobPortal.jobPortal.repository;

import com.jobPortal.jobPortal.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, String> {
    Optional<UserEntity> findByEmail(String email);
    Optional<UserEntity> findByUserName(String userName);
    Optional<UserEntity> findByUserNameOrEmail(String userName, String email);
}
