package com.b12.web;

import com.b12.service.LicenseTypeService;
import com.b12.web.dto.LicenseTypeDtos;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.b12.web.dto.LicenseTypeDtos.*;

@RestController
@RequestMapping("/api/license-types")
@RequiredArgsConstructor
public class LicenseTypeController {

    private final LicenseTypeService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public View create(@Valid @RequestBody Create dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<View> list(@RequestParam(required = false) Boolean archived) {
        return service.list(archived);
    }

    @GetMapping("/{id}")
    public View get(@PathVariable Long id) {
        return service.get(id);
    }

    @PutMapping("/{id}")
    public View update(@PathVariable Long id, @Valid @RequestBody Update dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
