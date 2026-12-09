package com.ethiocareer.repository;

import com.ethiocareer.entity.EmployerProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EmployerProfileRepository extends JpaRepository<EmployerProfile, Integer> {

    Optional<EmployerProfile> findByUserId(Integer userId);
}