package com.b12.web;

import com.b12.domain.SubTheme;
import com.b12.domain.Theme;
import com.b12.service.ThemeService;
import com.b12.web.dto.SubThemeDtos;
import com.b12.web.dto.ThemeDtos;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/themes")
@RequiredArgsConstructor
public class ThemeController {

    private final ThemeService themeService;

    @PostMapping
    public ThemeDtos create(@RequestBody ThemeDtos dto) {
        Theme created = themeService.create(dto);
        return toDto(created);
    }

    @GetMapping
    public List<ThemeDtos> findAll() {
        return themeService.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ThemeDtos get(@PathVariable Long id) {
        return toDto(themeService.get(id));
    }

    @PutMapping("/{id}")
    public ThemeDtos update(@PathVariable Long id, @RequestBody ThemeDtos dto) {
        Theme updated = themeService.update(id, dto);
        return toDto(updated);
    }

    // Archive / unarchive
    @PatchMapping("/{id}/archive")
    public ThemeDtos archive(@PathVariable Long id, @RequestParam boolean archived) {
        Theme updated = themeService.archive(id, archived);
        return toDto(updated);
    }

    // --- Mapping Entity -> DTO ---
    private ThemeDtos toDto(Theme theme) {
        ThemeDtos dto = new ThemeDtos();
        dto.setId(theme.getId());
        dto.setName(theme.getLabel()); // label -> name côté API
        dto.setDescription(theme.getDescription());
        dto.setArchived(theme.isArchived());

        // Mapping des sous-thèmes
        if (theme.getSubThemes() != null) {
            List<SubThemeDtos> subThemeDtos = theme.getSubThemes()
                    .stream()
                    .map(this::toSubThemeDto)
                    .collect(Collectors.toList());
            dto.setSubThemes(subThemeDtos);
        } else {
            dto.setSubThemes(List.of());
        }

        return dto;
    }

    private SubThemeDtos toSubThemeDto(SubTheme st) {
        SubThemeDtos dto = new SubThemeDtos();
        dto.setId(st.getId());
        dto.setName(st.getLabel()); // label -> name
        dto.setDescription(st.getDescription());
        dto.setHours(st.getHours());
        dto.setArchived(st.isArchived());
        dto.setThemeId(st.getTheme() != null ? st.getTheme().getId() : null);
        return dto;
    }
}
