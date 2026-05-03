package com.sesmos.hff.repository;

import com.sesmos.hff.entity.Stock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface StockRepository extends JpaRepository<Stock, String> {

    Optional<Stock> findByProductId(String productId);

    @Query("SELECT s FROM Stock s WHERE s.quantity <= s.threshold")
    List<Stock> findCriticalStocks();

    @Query("SELECT s FROM Stock s WHERE s.quantity <= 0")
    List<Stock> findOutOfStockProducts();

    @Query("SELECT COUNT(s) FROM Stock s WHERE s.quantity <= s.threshold")
    long countCriticalStocks();

    @Modifying
    @Transactional
    @Query("UPDATE Stock s SET s.quantity = s.quantity + :quantity WHERE s.product.id = :productId")
    void addStock(@Param("productId") String productId, @Param("quantity") Integer quantity);

    @Modifying
    @Transactional
    @Query("UPDATE Stock s SET s.quantity = s.quantity - :quantity WHERE s.product.id = :productId AND s.quantity >= :quantity")
    int removeStock(@Param("productId") String productId, @Param("quantity") Integer quantity);

    @Query("SELECT s FROM Stock s ORDER BY (s.quantity * 1.0 / s.threshold) ASC")
    List<Stock> findStocksByCriticalLevel();
}