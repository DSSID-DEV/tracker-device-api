package com.dssid.dev.tracker_device_api.core.repositories;

import com.dssid.dev.tracker_device_api.domain.entities.User;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

    @Query("select u from User u where u.username = :username and u.password = :password")
    Optional<User> findByUserNameAndPassword(@NotBlank String username, @NotBlank String password);
}
