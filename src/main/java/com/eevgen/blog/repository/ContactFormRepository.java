package com.eevgen.blog.repository;

import com.eevgen.blog.model.ContactFormRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ContactFormRepository extends JpaRepository<ContactFormRequest, Long> {

    Optional<ContactFormRequest> findTopByEmailOrderByTimeDesc(String email);

}
