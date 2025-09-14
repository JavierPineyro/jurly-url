package com.javierpineyro.jurly.infrastructure.persistence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SpringUrlRepository extends JpaRepository<UrlEntity, Long> {
    public Optional<UrlEntity> findByShorted(String shortUrl);

    @Query("SELECT u.shorted FROM url u WHERE u.shorted = :shorted")
    public Optional<String> checkIfAlreadyExist(@Param("shorted") String shorted);
}
