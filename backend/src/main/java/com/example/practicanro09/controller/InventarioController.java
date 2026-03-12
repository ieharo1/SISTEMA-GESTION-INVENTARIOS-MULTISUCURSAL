package com.example.practicanro09.controller;
import com.example.practicanro09.dto.InventarioDto;
import com.example.practicanro09.service.InventarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/inventarios")
public class InventarioController {
    private final InventarioService service;
    public InventarioController(InventarioService service) { this.service = service; }
    @GetMapping public List<InventarioDto> findAll() { return service.findAll(); }
    @GetMapping("/<built-in function id>") public InventarioDto findById(@PathVariable Long id) { return service.findById(id); }
    @PostMapping public InventarioDto create(@RequestBody InventarioDto dto) { return service.create(dto); }
    @PutMapping("/<built-in function id>") public InventarioDto update(@PathVariable Long id, @RequestBody InventarioDto dto) { return service.update(id, dto); }
    @DeleteMapping("/<built-in function id>") public ResponseEntity<Void> delete(@PathVariable Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
