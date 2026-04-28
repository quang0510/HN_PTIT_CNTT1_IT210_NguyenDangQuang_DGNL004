package org.example.test.config;

import lombok.RequiredArgsConstructor;
import org.example.test.model.Spacecraft;
import org.example.test.repository.SpacecraftRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final SpacecraftRepository repo;

    @Override
    public void run(String... args) {

        if(repo.count() == 0){

            repo.save(new Spacecraft(null,"Apollo 11","NASA", LocalDate.of(1969,7,16)));
            repo.save(new Spacecraft(null,"Dragon X1","SpaceX", LocalDate.of(2020,5,30)));
            repo.save(new Spacecraft(null,"Voyager 1","NASA", LocalDate.of(1977,9,5)));
            repo.save(new Spacecraft(null,"Falcon Crew","SpaceX", LocalDate.of(2022,3,2)));
            repo.save(new Spacecraft(null,"Enterprise","NASA", LocalDate.of(1976,9,17)));
            repo.save(new Spacecraft(null,"Orion Prime","NASA", LocalDate.of(2023,11,2)));
            repo.save(new Spacecraft(null,"Starship A1","SpaceX", LocalDate.of(2024,1,1)));
            repo.save(new Spacecraft(null,"Mars Explorer","ESA", LocalDate.of(2021,5,9)));
            repo.save(new Spacecraft(null,"Galaxy One","Blue Origin", LocalDate.of(2022,9,10)));
            repo.save(new Spacecraft(null,"Luna 25","Roscosmos", LocalDate.of(2023,8,10)));

        }
    }
}