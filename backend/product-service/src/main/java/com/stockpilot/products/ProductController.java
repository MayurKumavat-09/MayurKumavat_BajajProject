package com.stockpilot.products;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController @RequestMapping("/api/v1/products") @CrossOrigin(origins="*")
public class ProductController {
  private final ProductRepository products;
  public ProductController(ProductRepository products) { this.products=products; }
  @GetMapping public List<Product> all() { return products.findAll(); }
  @GetMapping("/{id}") public Product get(@PathVariable Long id) { return products.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found")); }
  @PostMapping @ResponseStatus(HttpStatus.CREATED) public Product create(@Valid @RequestBody Product p) { if(products.existsBySkuIgnoreCase(p.sku)) throw new ResponseStatusException(HttpStatus.CONFLICT,"SKU already exists"); p.id=null; return products.save(p); }
  @PutMapping("/{id}") public Product update(@PathVariable Long id,@Valid @RequestBody Product p) { Product old=get(id); p.id=old.id; return products.save(p); }
  @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void deactivate(@PathVariable Long id) { Product p=get(id); p.active=false; products.save(p); }
}
