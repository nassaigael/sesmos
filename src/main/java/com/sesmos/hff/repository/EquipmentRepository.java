package com.sesmos.hff.repository;

import com.sesmos.hff.entity.Equipment;
import com.sesmos.hff.entity.enums.EquipmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface EquipmentRepository extends JpaRepository<Equipment, String> {

    Optional<Equipment> findBySerialNumber(String serialNumber);

    boolean existsBySerialNumber(String serialNumber);

    List<Equipment> findByStatus(EquipmentStatus status);

    List<Equipment> findByProductId(String productId);

    List<Equipment> findByRegionId(String regionId);

    @Query("SELECT COUNT(e) FROM Equipment e WHERE e.status = :status")
    long countByStatus(@Param("status") EquipmentStatus status);

    @Query("SELECT e FROM Equipment e WHERE e.status != 'ACTIVE'")
    List<Equipment> findNonActiveEquipments();

    @Modifying
    @Transactional
    @Query("UPDATE Equipment e SET e.status = :status WHERE e.id = :id")
    void updateEquipmentStatus(@Param("id") String id, @Param("status") EquipmentStatus status);

    @Query("SELECT e.status, COUNT(e) FROM Equipment e GROUP BY e.status")
    List<Object[]> getEquipmentStatusDistribution();

    @Query("SELECT r.name, COUNT(e) FROM Equipment e JOIN e.region r GROUP BY r.name")
    List<Object[]> countEquipmentByRegion();
}