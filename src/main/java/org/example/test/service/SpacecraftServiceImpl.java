package org.example.test.service;

import lombok.RequiredArgsConstructor;
import org.example.test.model.Spacecraft;
import org.example.test.repository.SpacecraftRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SpacecraftServiceImpl implements SpacecraftService{
    private final SpacecraftRepository repository;


    @Override
    public Page<Spacecraft> getAll(int page, String keyword) {

        Pageable pageable = PageRequest.of(page, 5, Sort.by("id").descending());

        if(keyword != null && !keyword.isEmpty()) {
            return repository.findByNameContainingIgnoreCaseOrManufacturerContainingIgnoreCase(keyword, keyword, pageable);
        }
        return repository.findAll(pageable);
    }

    @Override
    public void save(Spacecraft spacecraft) {
        repository.save(spacecraft);
    }

    @Override
    public Spacecraft findById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
