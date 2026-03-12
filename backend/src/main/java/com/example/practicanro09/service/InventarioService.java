package com.example.practicanro09.service;
import com.example.practicanro09.dto.InventarioDto;
import com.example.practicanro09.entity.Inventario;
import com.example.practicanro09.repository.InventarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;import java.util.stream.Collectors;
@Service @Transactional
public class InventarioService {
    private final InventarioRepository repository;
    public InventarioService(InventarioRepository repository) { this.repository = repository; }
    public List<InventarioDto> findAll() { return repository.findAll().stream().map(this::toDto).collect(Collectors.toList()); }
    public InventarioDto findById(Long id) { return toDto(repository.findById(id).orElseThrow(() -> new RuntimeException("Inventario not found"))); }
    public InventarioDto create(InventarioDto dto) { Inventario entity = toEntity(dto); entity.setId(null); return toDto(repository.save(entity)); }
    public InventarioDto update(Long id, InventarioDto dto) { Inventario entity = toEntity(dto); entity.setId(id); return toDto(repository.save(entity)); }
    public void delete(Long id) { repository.deleteById(id); }
    private Inventario toEntity(InventarioDto dto) { Inventario entity = new Inventario(); entity.setSucursalId(dto.getSucursalId());
    entity.setProductoId(dto.getProductoId());
    entity.setStock(dto.getStock());
    entity.setMinimo(dto.getMinimo()); return entity; }
    private InventarioDto toDto(Inventario entity) { InventarioDto dto = new InventarioDto(); dto.setId(entity.getId());
    dto.setSucursalId(entity.getSucursalId());
    dto.setProductoId(entity.getProductoId());
    dto.setStock(entity.getStock());
    dto.setMinimo(entity.getMinimo()); return dto; }
}
