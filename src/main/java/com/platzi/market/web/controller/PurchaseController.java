package com.platzi.market.web.controller;

import com.platzi.market.domain.dto.Purchase;
import com.platzi.market.domain.service.PurchaseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/purchases")
public class PurchaseController {
    private final PurchaseService purchaseService;

    public PurchaseController(PurchaseService purchaseService) {
        this.purchaseService = purchaseService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Purchase> getById(@PathVariable("id") Long purchaseId){
        return purchaseService.getById(purchaseId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.noContent().build());
    }

    @GetMapping("/clients/{clientId}")
    public ResponseEntity<List<Purchase>> getByClient(@PathVariable Long clientId){
        return ResponseEntity.ok(purchaseService.getByClient(clientId));
    }

    @PostMapping
    public ResponseEntity<Purchase> save(@RequestBody Purchase purchase){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(purchaseService.save(purchase));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long purchaseId){
        if(purchaseService.delete(purchaseId)) return ResponseEntity.ok().build();
        return ResponseEntity.notFound().build();
    }
}
