package com.tapiceria.repository;

import com.tapiceria.model.PortfolioItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PortfolioRepository extends JpaRepository<PortfolioItem, Long> {
    
    @Query("SELECT p FROM PortfolioItem p ORDER BY p.createdAt DESC")
    List<PortfolioItem> findAllOrderByCreatedAtDesc();
}