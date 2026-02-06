package com.b12.service;

import com.b12.domain.SubTheme;
import com.b12.domain.Theme;
import com.b12.repository.SubThemeRepository;
import com.b12.repository.ThemeRepository;
import com.b12.web.dto.SubThemeDtos;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SubThemeService {

    private final SubThemeRepository subThemeRepository;
    private final ThemeRepository themeRepository;

    public SubTheme create(SubThemeDtos dto) {
        if (dto.getThemeId() == null) {
            throw new IllegalArgumentException("themeId is required");
        }

        Theme theme = themeRepository.findById(dto.getThemeId())
                .orElseThrow(() -> new IllegalArgumentException("Theme not found: " + dto.getThemeId()));

        String label = normalize(dto.getName());

        SubTheme subTheme = SubTheme.builder()
                .theme(theme)
                .label(label)
                .description(dto.getDescription())
                .hours(dto.getHours())
                .archived(false)
                .build();

        try {
            return subThemeRepository.save(subTheme);
        } catch (DataIntegrityViolationException e) {
            // contrainte unique (theme_id + label)
            throw new IllegalArgumentException(
                    "SubTheme label already exists for this theme: " + label
            );
        }
    }

    public List<SubTheme> findByTheme(Long themeId) {
        if (themeId == null) {
            throw new IllegalArgumentException("themeId is required");
        }
        return subThemeRepository.findByThemeIdOrderByLabelAsc(themeId);
    }

    public SubTheme get(Long id) {
        return subThemeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("SubTheme not found: " + id));
    }

    public SubTheme archive(Long id, boolean archived) {
        SubTheme st = get(id);
        st.setArchived(archived);
        return subThemeRepository.save(st);
    }

    public SubTheme update(Long id, SubThemeDtos dto) {
        SubTheme st = get(id);

        // Changer éventuellement le thème
        if (dto.getThemeId() != null &&
                !dto.getThemeId().equals(st.getTheme().getId())) {

            Theme newTheme = themeRepository.findById(dto.getThemeId())
                    .orElseThrow(() ->
                            new IllegalArgumentException("Theme not found: " + dto.getThemeId()));
            st.setTheme(newTheme);
        }

        if (dto.getName() != null) {
            st.setLabel(normalize(dto.getName()));
        }

        if (dto.getDescription() != null) {
            st.setDescription(dto.getDescription());
        }

        if (dto.getHours() != null) {
            st.setHours(dto.getHours());
        }

        try {
            return subThemeRepository.save(st);
        } catch (DataIntegrityViolationException e) {
            throw new IllegalArgumentException(
                    "SubTheme label already exists for this theme: " + st.getLabel()
            );
        }
    }

    private String normalize(String s) {
        if (s == null || s.trim().isEmpty()) {
            throw new IllegalArgumentException("SubTheme name/label is required");
        }
        return s.trim();
    }
}
