package com.b12.repository;

import com.b12.domain.Theme;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ThemeRepository extends JpaRepository<Theme, Long> {
    Optional<Theme> findByLabelIgnoreCase(String label);
}
