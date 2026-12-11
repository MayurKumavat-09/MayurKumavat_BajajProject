package com.stockpilot.products;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity @Table(name="products", uniqueConstraints=@UniqueConstraint(columnNames="sku"))
public class Product {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
  @NotBlank @Column(nullable=false, unique=true) public String sku;
  @NotBlank @Column(nullable=false) public String name;
  public String category;
  @NotNull @PositiveOrZero @Column(nullable=false, precision=12, scale=2) public BigDecimal unitPrice;
  @PositiveOrZero public int reorderLevel=10;
  public boolean active=true;
}
