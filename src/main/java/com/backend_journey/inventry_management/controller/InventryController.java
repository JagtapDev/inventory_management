package com.backend_journey.inventry_management.controller;

import com.backend_journey.inventry_management.dto.InventryRequestDto;
import com.backend_journey.inventry_management.dto.InventryResponseDto;
import com.backend_journey.inventry_management.service.InventryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventry")
@RequiredArgsConstructor
public class InventryController {

    private final InventryService inventryService;

    @PostMapping
    public ResponseEntity<InventryResponseDto>
    createInventry(@RequestBody InventryRequestDto inventryRequestDto){
        InventryResponseDto created = inventryService.createInventry(inventryRequestDto);
        return new ResponseEntity<>(created, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<InventryResponseDto>
    updateInventry(@PathVariable Long id, @RequestBody InventryRequestDto inventryRequestDto){
        InventryResponseDto updated = inventryService.updateInventry(id,inventryRequestDto);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/{id}")
    public ResponseEntity<InventryResponseDto>
    getInventryById(@PathVariable Long id){
        return ResponseEntity.ok(inventryService.getProductById(id));
    }

    @GetMapping
    public ResponseEntity<List<InventryResponseDto>>
    getAllInventry(){
        return ResponseEntity.ok(inventryService.getAllProducts());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>
    deleteInventry(@PathVariable Long id){
        inventryService.deleteProductById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
