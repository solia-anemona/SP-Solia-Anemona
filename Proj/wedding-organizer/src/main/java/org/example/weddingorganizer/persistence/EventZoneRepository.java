package org.example.weddingorganizer.persistence;

import org.example.weddingorganizer.model.EventZone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EventZoneRepository extends JpaRepository<EventZone, Long> {
}