package com.stockpilot.inventory;
import jakarta.persistence.*;
@Entity @Table(name="stock", uniqueConstraints=@UniqueConstraint(columnNames={"productId","warehouseId"}))
public class Stock {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(name="product_id",nullable=false) public Long productId;
 @Column(name="warehouse_id",nullable=false) public Long warehouseId;
 @Column(nullable=false) public int quantity;
 @Column(nullable=false) public int reserved;
}
