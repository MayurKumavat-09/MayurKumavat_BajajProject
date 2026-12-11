package com.stockpilot.inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface StockRepository extends JpaRepository<Stock,Long> { Optional<Stock> findByProductIdAndWarehouseId(Long p,Long w); }
