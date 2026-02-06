package com.b12.service;

import com.b12.domain.LicenseType;
import com.b12.repository.LicenseTypeRepository;
import com.b12.web.dto.LicenseTypeDtos;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static com.b12.web.dto.LicenseTypeDtos.*;

@Service
@RequiredArgsConstructor
@Transactional
public class LicenseTypeService {

    private final LicenseTypeRepository repo;

    public View create(Create dto) {
        if (repo.existsByCodeIgnoreCase(dto.code())) {
            throw new IllegalArgumentException("LicenseType code already exists: " + dto.code());
        }

        LicenseType saved = repo.save(LicenseType.builder()
                .code(dto.code().trim())
                .label(dto.label().trim())
                .description(dto.description() == null ? null : dto.description().trim())
                .archived(false)
                .build());

        return toView(saved);
    }

    @Transactional(readOnly = true)
    public List<View> list(Boolean archived) {
        return repo.findAll().stream()
                .filter(x -> archived == null || x.isArchived() == archived)
                .map(this::toView)
                .toList();
    }

    @Transactional(readOnly = true)
    public View get(Long id) {
        LicenseType lt = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("LicenseType not found: " + id));
        return toView(lt);
    }

    public View update(Long id, Update dto) {
        LicenseType lt = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("LicenseType not found: " + id));

        lt.setLabel(dto.label().trim());
        lt.setDescription(dto.description() == null ? null : dto.description().trim());
        lt.setArchived(dto.archived());

        return toView(lt);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new IllegalArgumentException("LicenseType not found: " + id);
        }
        repo.deleteById(id);
    }

    private View toView(LicenseType lt) {
        return new View(
                lt.getId(),
                lt.getCode(),
                lt.getLabel(),
                lt.getDescription(),
                lt.isArchived(),
                lt.getCreatedAt(),
                lt.getUpdatedAt()
        );
    }

}
