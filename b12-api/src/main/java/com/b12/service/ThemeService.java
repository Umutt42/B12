package com.b12.service;

import com.b12.domain.Theme;
import com.b12.repository.ThemeRepository;
import com.b12.web.dto.ThemeDtos;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ThemeService {

    private final ThemeRepository themeRepository;

    public Theme create(ThemeDtos dto) {
        String label = normalize(dto.getName());

        themeRepository.findByLabelIgnoreCase(label).ifPresent(t -> {
            throw new IllegalArgumentException("Theme label already exists: " + label);
        });

        Theme theme = Theme.builder()
                .label(label)
                .description(dto.getDescription())
                .archived(false)
                .build();

        return themeRepository.save(theme);
    }

    public List<Theme> findAll() {
        return themeRepository.findAll();
    }

    public Theme get(Long id) {
        return themeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Theme not found: " + id));
    }

    public Theme archive(Long id, boolean archived) {
        Theme theme = get(id);
        theme.setArchived(archived);
        return themeRepository.save(theme);
    }

    public Theme update(Long id, ThemeDtos dto) {
        Theme theme = get(id);

        String newLabel = normalize(dto.getName());

        // Vérifie unicité seulement si le label change
        if (!theme.getLabel().equalsIgnoreCase(newLabel)) {
            themeRepository.findByLabelIgnoreCase(newLabel).ifPresent(existing -> {
                throw new IllegalArgumentException("Theme label already exists: " + newLabel);
            });
            theme.setLabel(newLabel);
        }

        theme.setDescription(dto.getDescription());
        return themeRepository.save(theme);
    }

    private String normalize(String s) {
        if (s == null || s.trim().isEmpty()) {
            throw new IllegalArgumentException("Theme name/label is required");
        }
        return s.trim();
    }
}
