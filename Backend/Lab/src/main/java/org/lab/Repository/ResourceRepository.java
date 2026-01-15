package org.lab.Repository;

import org.lab.Entity.Resource;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResourceRepository extends JpaRepository<Resource, Long> {
    List<Resource> findByLab_LabId(Long labId);        // lab-specific resources
    List<Resource> findByLabIsNull();                  // shared resources (optional design)
}
