package com.stockpilot.products;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProductRepository extends JpaRepository<Product,Long> { boolean existsBySkuIgnoreCase(String sku); }
