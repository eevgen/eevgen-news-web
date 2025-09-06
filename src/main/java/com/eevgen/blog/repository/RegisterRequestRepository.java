package com.eevgen.blog.repository;

import com.eevgen.blog.model.RegisterRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RegisterRequestRepository extends JpaRepository<RegisterRequest, Long> {

    Optional<RegisterRequest> findByEmail(String email);

}
