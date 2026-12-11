package com.stockpilot.inventory;
import jakarta.persistence.*;
import java.time.Instant;
@Entity @Table(name="stock_movements") public class Movement {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 public Long productId,warehouseId; public int quantity;
 @Column(nullable=false) public String type;
 @Column(nullable=false) public Instant createdAt=Instant.now();
 protected Movement() {}
 public Movement(Long p,Long w,int q,String t) { productId=p; warehouseId=w; quantity=q; type=t; }
}
