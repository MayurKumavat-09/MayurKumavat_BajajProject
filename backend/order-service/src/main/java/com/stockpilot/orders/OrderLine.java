package com.stockpilot.orders;
import jakarta.persistence.*;
@Entity @Table(name="sales_order_items") public class OrderLine {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(nullable=false) public Long productId;
 @Column(nullable=false) public int quantity;
 protected OrderLine(){}
 public OrderLine(Long p,int q){productId=p;quantity=q;}
}
