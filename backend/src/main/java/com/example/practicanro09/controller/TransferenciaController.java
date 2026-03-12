package com.example.practicanro09.controller;
import com.example.practicanro09.dto.TransferenciaDto;
import com.example.practicanro09.service.TransferenciaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/transferencias")
public class TransferenciaController {
    private final TransferenciaService service;
    public TransferenciaController(TransferenciaService service) { this.service = service; }
    @GetMapping public List<TransferenciaDto> findAll() { return service.findAll(); }
    @GetMapping("/<built-in function id>") public TransferenciaDto findById(@PathVariable Long id) { return service.findById(id); }
    @PostMapping public TransferenciaDto create(@RequestBody TransferenciaDto dto) { return service.create(dto); }
    @PutMapping("/<built-in function id>") public TransferenciaDto update(@PathVariable Long id, @RequestBody TransferenciaDto dto) { return service.update(id, dto); }
    @DeleteMapping("/<built-in function id>") public ResponseEntity<Void> delete(@PathVariable Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
