package org.example.test.service;


import org.example.test.model.Spacecraft;
import org.springframework.data.domain.Page;

public interface SpacecraftService {
    Page<Spacecraft> getAll(int page, String keyword);

    void save(Spacecraft spacecraft);

    Spacecraft findById(Long id);

    void delete(Long id);

}
