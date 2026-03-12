package com.example.practicanro09.controller;
import com.example.practicanro09.dto.SucursalDto;
import com.example.practicanro09.service.SucursalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/sucursals")
public class SucursalController {
    private final SucursalService service;
    public SucursalController(SucursalService service) { this.service = service; }
    @GetMapping public List<SucursalDto> findAll() { return service.findAll(); }
    @GetMapping("/<built-in function id>") public SucursalDto findById(@PathVariable Long id) { return service.findById(id); }
    @PostMapping public SucursalDto create(@RequestBody SucursalDto dto) { return service.create(dto); }
    @PutMapping("/<built-in function id>") public SucursalDto update(@PathVariable Long id, @RequestBody SucursalDto dto) { return service.update(id, dto); }
    @DeleteMapping("/<built-in function id>") public ResponseEntity<Void> delete(@PathVariable Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
