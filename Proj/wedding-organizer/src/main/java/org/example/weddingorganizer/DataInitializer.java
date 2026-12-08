package org.example.weddingorganizer;

import org.example.weddingorganizer.model.*;
import org.example.weddingorganizer.persistence.EventZoneRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(EventZoneRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                EventZone wedding = new EventZone("Nunta Ana & Andrei");

                EventZone restaurant = new EventZone("Receptie & Restaurant");
                restaurant.add(new ExpenseItem("Avans Meniu & Sala", 15000.0, true));
                restaurant.add(new ExpenseItem("Rest plata meniuri", 25000.0, false));
                restaurant.add(new GuestGroup("Familia Popescu", 12, "2 meniuri vegetariene"));
                restaurant.add(new GuestGroup("Prieteni Facultate", 18, "Fara restrictii"));

                EventZone decor = new EventZone("Decor & Muzica");
                decor.add(new VendorContact("DJ Alex & Band", "Muzica", "0722111222"));
                decor.add(new ExpenseItem("Aranjamente florale", 4500.0, true));
                decor.add(new MoodboardImage("Arcada flori albe", "https://images.unsplash.com/photo-1519225421980-715cb0215aed?w=300"));

                wedding.add(restaurant);
                wedding.add(decor);

                repository.save(wedding);
            }
        };
    }
}