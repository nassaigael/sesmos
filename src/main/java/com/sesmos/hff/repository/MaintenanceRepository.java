package com.sesmos.hff.repository;

import com.sesmos.hff.entity.Maintenance;
import com.sesmos.hff.entity.enums.MaintenanceStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface MaintenanceRepository extends JpaRepository<Maintenance, String> {

    List<Maintenance> findByEquipmentId(String equipmentId);

    List<Maintenance> findByTechnicianId(String technicianId);

    List<Maintenance> findByStatus(MaintenanceStatus status);

    Page<Maintenance> findByStatus(MaintenanceStatus status, Pageable pageable);

    @Query("SELECT m FROM Maintenance m WHERE m.startDate BETWEEN :startDate AND :endDate")
    List<Maintenance> findMaintenancesBetweenDates(@Param("startDate") LocalDateTime startDate,
                                                   @Param("endDate") LocalDateTime endDate);

    @Query("SELECT m FROM Maintenance m WHERE m.equipment.id = :equipmentId AND m.status != 'TERMINE'")
    List<Maintenance> findActiveMaintenancesByEquipment(@Param("equipmentId") String equipmentId);

    @Modifying
    @Transactional
    @Query("UPDATE Maintenance m SET m.status = :status WHERE m.id = :id")
    void updateMaintenanceStatus(@Param("id") String id, @Param("status") MaintenanceStatus status);

    @Query("SELECT COUNT(m) FROM Maintenance m WHERE m.status = :status")
    long countByStatus(@Param("status") MaintenanceStatus status);

    @Query("SELECT m.technician.id, COUNT(m) FROM Maintenance m WHERE m.status = 'TERMINE' GROUP BY m.technician.id")
    List<Object[]> countCompletedMaintenancesByTechnician();
}