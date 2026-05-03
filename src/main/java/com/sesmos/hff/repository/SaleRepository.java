package com.sesmos.hff.repository;

import com.sesmos.hff.entity.Sale;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SaleRepository extends JpaRepository<Sale, String> {

    Page<Sale> findByDateBetween(LocalDateTime startDate, LocalDateTime endDate, Pageable pageable);

    List<Sale> findByUserId(String userId);

    List<Sale> findByProductId(String productId);

    List<Sale> findByRegionId(String regionId);

    @Query("SELECT SUM(s.totalPrice) FROM Sale s WHERE s.date BETWEEN :startDate AND :endDate")
    Double calculateTotalRevenue(@Param("startDate") LocalDateTime startDate,
                                 @Param("endDate") LocalDateTime endDate);

    @Query("SELECT SUM(s.quantity) FROM Sale s WHERE s.product.id = :productId AND s.date BETWEEN :startDate AND :endDate")
    Long calculateTotalQuantitySold(@Param("productId") String productId,
                                    @Param("startDate") LocalDateTime startDate,
                                    @Param("endDate") LocalDateTime endDate);

    @Query("SELECT FUNCTION('DATE', s.date) as date, SUM(s.totalPrice) as revenue " +
            "FROM Sale s " +
            "WHERE s.date BETWEEN :startDate AND :endDate " +
            "GROUP BY FUNCTION('DATE', s.date) " +
            "ORDER BY FUNCTION('DATE', s.date)")
    List<Object[]> findDailyRevenue(@Param("startDate") LocalDateTime startDate,
                                    @Param("endDate") LocalDateTime endDate);

    @Query("SELECT FUNCTION('MONTH', s.date) as month, SUM(s.totalPrice) as revenue " +
            "FROM Sale s " +
            "WHERE s.date BETWEEN :startDate AND :endDate " +
            "GROUP BY FUNCTION('MONTH', s.date) " +
            "ORDER BY FUNCTION('MONTH', s.date)")
    List<Object[]> findMonthlyRevenue(@Param("startDate") LocalDateTime startDate,
                                      @Param("endDate") LocalDateTime endDate);

    @Query("SELECT p.id, p.name, p.imageUrl, SUM(s.quantity) as totalQuantity, SUM(s.totalPrice) as totalRevenue " +
            "FROM Sale s JOIN s.product p " +
            "WHERE s.date BETWEEN :startDate AND :endDate " +
            "GROUP BY p.id, p.name, p.imageUrl " +
            "ORDER BY totalRevenue DESC")
    List<Object[]> findTopProducts(@Param("startDate") LocalDateTime startDate,
                                   @Param("endDate") LocalDateTime endDate,
                                   Pageable pageable);

    @Query("SELECT r.id, r.name, r.latitude, r.longitude, SUM(s.totalPrice) as revenue " +
            "FROM Sale s JOIN s.region r " +
            "WHERE s.date BETWEEN :startDate AND :endDate " +
            "GROUP BY r.id, r.name, r.latitude, r.longitude")
    List<Object[]> findRevenueByRegion(@Param("startDate") LocalDateTime startDate,
                                       @Param("endDate") LocalDateTime endDate);

    @Query("SELECT COUNT(s) FROM Sale s WHERE s.date BETWEEN :startDate AND :endDate")
    Long countSalesBetweenDates(@Param("startDate") LocalDateTime startDate,
                                @Param("endDate") LocalDateTime endDate);

    @Query("SELECT COALESCE(SUM(s.totalPrice), 0) FROM Sale s WHERE s.date >= :date")
    Double findRevenueSince(@Param("date") LocalDateTime date);
}