package com.paresh.projects.airBnbApp.Repository;

import com.paresh.projects.airBnbApp.Entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryRepository extends JpaRepository<Inventory,Long> {
}
