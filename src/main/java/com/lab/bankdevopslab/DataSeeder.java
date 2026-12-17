package com.lab.bankdevopslab;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final AccountRepository repository;

    public DataSeeder(AccountRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() == 0) {
            repository.save(new Account("1001", "Budi", 7500000));
            repository.save(new Account("1002", "Sari", 12000000));
        }
    }
}
