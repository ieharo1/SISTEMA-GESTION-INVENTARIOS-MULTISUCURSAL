package com.example.practicanro09.service;
import com.example.practicanro09.dto.TransferenciaDto;
import com.example.practicanro09.entity.Transferencia;
import com.example.practicanro09.repository.TransferenciaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;import java.util.stream.Collectors;
@Service @Transactional
public class TransferenciaService {
    private final TransferenciaRepository repository;
    public TransferenciaService(TransferenciaRepository repository) { this.repository = repository; }
    public List<TransferenciaDto> findAll() { return repository.findAll().stream().map(this::toDto).collect(Collectors.toList()); }
    public TransferenciaDto findById(Long id) { return toDto(repository.findById(id).orElseThrow(() -> new RuntimeException("Transferencia not found"))); }
    public TransferenciaDto create(TransferenciaDto dto) { Transferencia entity = toEntity(dto); entity.setId(null); return toDto(repository.save(entity)); }
    public TransferenciaDto update(Long id, TransferenciaDto dto) { Transferencia entity = toEntity(dto); entity.setId(id); return toDto(repository.save(entity)); }
    public void delete(Long id) { repository.deleteById(id); }
    private Transferencia toEntity(TransferenciaDto dto) { Transferencia entity = new Transferencia(); entity.setOrigenId(dto.getOrigenId());
    entity.setDestinoId(dto.getDestinoId());
    entity.setFecha(dto.getFecha());
    entity.setEstado(dto.getEstado());
    entity.setObservacion(dto.getObservacion()); return entity; }
    private TransferenciaDto toDto(Transferencia entity) { TransferenciaDto dto = new TransferenciaDto(); dto.setId(entity.getId());
    dto.setOrigenId(entity.getOrigenId());
    dto.setDestinoId(entity.getDestinoId());
    dto.setFecha(entity.getFecha());
    dto.setEstado(entity.getEstado());
    dto.setObservacion(entity.getObservacion()); return dto; }
}
