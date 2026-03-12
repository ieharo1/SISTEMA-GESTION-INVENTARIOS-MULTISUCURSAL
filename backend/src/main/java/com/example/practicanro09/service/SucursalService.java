package com.example.practicanro09.service;
import com.example.practicanro09.dto.SucursalDto;
import com.example.practicanro09.entity.Sucursal;
import com.example.practicanro09.repository.SucursalRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;import java.util.stream.Collectors;
@Service @Transactional
public class SucursalService {
    private final SucursalRepository repository;
    public SucursalService(SucursalRepository repository) { this.repository = repository; }
    public List<SucursalDto> findAll() { return repository.findAll().stream().map(this::toDto).collect(Collectors.toList()); }
    public SucursalDto findById(Long id) { return toDto(repository.findById(id).orElseThrow(() -> new RuntimeException("Sucursal not found"))); }
    public SucursalDto create(SucursalDto dto) { Sucursal entity = toEntity(dto); entity.setId(null); return toDto(repository.save(entity)); }
    public SucursalDto update(Long id, SucursalDto dto) { Sucursal entity = toEntity(dto); entity.setId(id); return toDto(repository.save(entity)); }
    public void delete(Long id) { repository.deleteById(id); }
    private Sucursal toEntity(SucursalDto dto) { Sucursal entity = new Sucursal(); entity.setNombre(dto.getNombre());
    entity.setDireccion(dto.getDireccion());
    entity.setTelefono(dto.getTelefono()); return entity; }
    private SucursalDto toDto(Sucursal entity) { SucursalDto dto = new SucursalDto(); dto.setId(entity.getId());
    dto.setNombre(entity.getNombre());
    dto.setDireccion(entity.getDireccion());
    dto.setTelefono(entity.getTelefono()); return dto; }
}
