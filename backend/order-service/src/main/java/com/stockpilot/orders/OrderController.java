package com.stockpilot.orders;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
@RestController @RequestMapping("/api/v1/sales-orders") @CrossOrigin(origins="*") public class OrderController {
 private final OrderRepository orders; private final RestClient inventory;
 public record Line(@NotNull Long productId,@Positive int quantity){}
 public record CreateOrder(@NotNull Long customerId,@NotNull Long warehouseId,@NotEmpty List<@Valid Line> lines){}
 public OrderController(OrderRepository orders,@Value("${inventory.url:http://localhost:8083}") String inventoryUrl){this.orders=orders;this.inventory=RestClient.builder().baseUrl(inventoryUrl).build();}
 @GetMapping public List<SalesOrder> all(){return orders.findAll();}
 @GetMapping("/{id}") public SalesOrder get(@PathVariable Long id){return orders.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Order not found"));}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public SalesOrder create(@Valid @RequestBody CreateOrder body){SalesOrder o=new SalesOrder();o.orderNumber="SO-%d-%05d".formatted(System.currentTimeMillis(),ThreadLocalRandom.current().nextInt(100000));o.customerId=body.customerId;o.warehouseId=body.warehouseId;o.lines=new ArrayList<>(body.lines.stream().map(l->new OrderLine(l.productId,l.quantity)).toList());List<Line> reserved=new ArrayList<>();for(Line l:body.lines){try{inventory.post().uri("/api/v1/inventory/reserve").body(Map.of("productId",l.productId,"warehouseId",body.warehouseId,"quantity",l.quantity)).retrieve().toBodilessEntity();reserved.add(l);}catch(Exception e){for(Line r:reserved){try{inventory.post().uri("/api/v1/inventory/release").body(Map.of("productId",r.productId,"warehouseId",body.warehouseId,"quantity",r.quantity)).retrieve().toBodilessEntity();}catch(Exception ignored){}}throw new ResponseStatusException(HttpStatus.CONFLICT,"Could not reserve product "+l.productId+": "+e.getMessage());}}return orders.save(o);}
 @PostMapping("/{id}/dispatch") public SalesOrder dispatch(@PathVariable Long id){SalesOrder o=get(id);if(!o.status.equals("CONFIRMED"))throw new ResponseStatusException(HttpStatus.CONFLICT,"Order is not dispatchable");for(OrderLine l:o.lines)inventory.post().uri("/api/v1/inventory/dispatch").body(Map.of("productId",l.productId,"warehouseId",o.warehouseId,"quantity",l.quantity)).retrieve().toBodilessEntity();o.status="DISPATCHED";return orders.save(o);}
}
