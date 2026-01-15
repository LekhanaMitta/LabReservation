package org.lab.Repository;

import org.lab.Entity.LabSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LabScheduleRepository extends JpaRepository<LabSchedule, Long> {
    List<LabSchedule> findByLab_LabIdAndIsActiveTrue(Long labId);
}
