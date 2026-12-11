package com.stockpilot.orders;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.*;
@Entity @Table(name="sales_orders") public class SalesOrder {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(nullable=false,unique=true) public String orderNumber;
 @Column(nullable=false) public Long customerId;
 @Column(nullable=false) public Long warehouseId;
 @Column(nullable=false) public String status="CONFIRMED";
 @Column(nullable=false) public Instant createdAt=Instant.now();
 @OneToMany(cascade=CascadeType.ALL,orphanRemoval=true) @JoinColumn(name="order_id") public List<OrderLine> lines=new ArrayList<>();
 protected SalesOrder(){}
}
