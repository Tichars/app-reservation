package dio.acc.gof_patterns.web.controller;

import dio.acc.gof_patterns.domain.roomstate.RoomStatus;
import dio.acc.gof_patterns.domain.roomstate.RoomType;
import dio.acc.gof_patterns.repository.RoomRepository;
import dio.acc.gof_patterns.web.dto.RoomDTO;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {
    private final RoomRepository repo;
    public RoomController(RoomRepository repo) { this.repo = repo; }

    @GetMapping
    public List<RoomDTO> list() {
        return repo.findAll().stream()
                .map(r -> new RoomDTO(r.getId(),
                        r.getNumero(),
                        r.getTipo(),
                        r.getStatus(),
                        r.getDiaria()))
                .toList();
    }

    @GetMapping("/available")
    public List<RoomDTO> available() {
        return repo.findByStatus(RoomStatus.DISPONIVEL).stream()
                .map(r -> new RoomDTO(r.getId(),
                        r.getNumero(),
                        r.getTipo(),
                        r.getStatus(),
                        r.getDiaria()))
                .toList();
    }

    @GetMapping("/available/{type}")
    public List<RoomDTO> byType(@PathVariable RoomType type) {
        return repo.findByTipoAndStatus(type, RoomStatus.DISPONIVEL).stream()
                .map(r -> new RoomDTO(r.getId(),
                        r.getNumero(),
                        r.getTipo(),
                        r.getStatus(),
                        r.getDiaria()))
                .toList();
    }
}

