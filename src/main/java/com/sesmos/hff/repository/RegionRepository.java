package com.sesmos.hff.repository;

import com.sesmos.hff.entity.Region;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RegionRepository extends JpaRepository<Region, String> {

    Optional<Region> findByName(String name);

    boolean existsByName(String name);

    @Query("SELECT r FROM Region r WHERE r.country = :country")
    List<Region> findByCountry(@Param("country") String country);
}