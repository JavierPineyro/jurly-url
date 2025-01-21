package com.javierpineyro.jurly.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringUrlRepository extends JpaRepository<UrlEntity, Long> {
    public Optional<UrlEntity> findByShorted(String shortUrl);
}
