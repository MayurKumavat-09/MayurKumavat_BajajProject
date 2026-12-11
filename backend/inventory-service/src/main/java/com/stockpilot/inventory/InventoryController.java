package com.stockpilot.inventory;
import jakarta.transaction.Transactional;
import jakarta.validation.constraints.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;
@RestController @RequestMapping("/api/v1/inventory") @CrossOrigin(origins="*") public class InventoryController {
 private final StockRepository stock; private final MovementRepository movements;
 public InventoryController(StockRepository s,MovementRepository m){stock=s;movements=m;}
 public record Change(@NotNull Long productId,@NotNull Long warehouseId,@Positive int quantity){}
 @GetMapping public List<Stock> all(){return stock.findAll();}
 @GetMapping("/movements") public List<Movement> history(){return movements.findAll();}
 @PostMapping("/receive") @Transactional public Stock receive(@jakarta.validation.Valid @RequestBody Change c){Stock s=stock.findByProductIdAndWarehouseId(c.productId,c.warehouseId).orElseGet(()->{Stock n=new Stock();n.productId=c.productId;n.warehouseId=c.warehouseId;return n;});s.quantity+=c.quantity;movements.save(new Movement(c.productId,c.warehouseId,c.quantity,"RECEIVE"));return stock.save(s);}
 @PostMapping("/reserve") @Transactional public Stock reserve(@jakarta.validation.Valid @RequestBody Change c){Stock s=stock.findByProductIdAndWarehouseId(c.productId,c.warehouseId).orElseThrow(()->new ResponseStatusException(HttpStatus.CONFLICT,"No stock for product at warehouse"));if(s.quantity-s.reserved<c.quantity)throw new ResponseStatusException(HttpStatus.CONFLICT,"Insufficient available stock");s.reserved+=c.quantity;movements.save(new Movement(c.productId,c.warehouseId,-c.quantity,"RESERVE"));return stock.save(s);}
 @PostMapping("/release") @Transactional public Stock release(@jakarta.validation.Valid @RequestBody Change c){Stock s=stock.findByProductIdAndWarehouseId(c.productId,c.warehouseId).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));if(s.reserved<c.quantity)throw new ResponseStatusException(HttpStatus.CONFLICT,"Quantity is not reserved");s.reserved-=c.quantity;movements.save(new Movement(c.productId,c.warehouseId,c.quantity,"RELEASE"));return stock.save(s);}
 @PostMapping("/dispatch") @Transactional public Stock dispatch(@jakarta.validation.Valid @RequestBody Change c){Stock s=stock.findByProductIdAndWarehouseId(c.productId,c.warehouseId).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));if(s.reserved<c.quantity||s.quantity<c.quantity)throw new ResponseStatusException(HttpStatus.CONFLICT,"Quantity is not reserved");s.reserved-=c.quantity;s.quantity-=c.quantity;movements.save(new Movement(c.productId,c.warehouseId,-c.quantity,"DISPATCH"));return stock.save(s);}
}
