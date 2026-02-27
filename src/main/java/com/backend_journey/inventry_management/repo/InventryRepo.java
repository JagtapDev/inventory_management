package com.backend_journey.inventry_management.repo;

import com.backend_journey.inventry_management.entity.Inventry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InventryRepo extends JpaRepository<Inventry,Long> {
}
