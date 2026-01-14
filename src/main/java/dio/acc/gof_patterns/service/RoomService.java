package dio.acc.gof_patterns.service;

import dio.acc.gof_patterns.domain.roomstate.Room;
import dio.acc.gof_patterns.domain.roomstate.RoomStatus;
import dio.acc.gof_patterns.repository.RoomRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RoomService {
    private final RoomRepository roomRepo;

    public RoomService(RoomRepository roomRepo) { this.roomRepo = roomRepo; }

    @Transactional
    public Room block(Long roomId) {
        Room r = roomRepo.findById(roomId).orElseThrow();
        if (r.getStatus() != RoomStatus.DISPONIVEL) {
            throw new IllegalStateException("Quarto não disponível para bloqueio");
        }
        r.setStatus(RoomStatus.BLOQUEADO);
        return roomRepo.save(r);
    }

    @Transactional
    public Room occupy(Long roomId) {
        Room r = roomRepo.findById(roomId).orElseThrow();
        if (r.getStatus() != RoomStatus.BLOQUEADO) {
            throw new IllegalStateException("Check-in só pode ocorrer de BLOQUEADO");
        }
        r.setStatus(RoomStatus.OCUPADO);
        return roomRepo.save(r);
    }

    @Transactional
    public Room vacate(Long roomId) {
        Room r = roomRepo.findById(roomId).orElseThrow();
        if (r.getStatus() != RoomStatus.OCUPADO) {
            throw new IllegalStateException("Check-out só pode ocorrer de OCUPADO");
        }
        r.setStatus(RoomStatus.DESOCUPADO);
        return roomRepo.save(r);
    }

    @Transactional
    public Room clean(Long roomId) {
        Room r = roomRepo.findById(roomId).orElseThrow();
        if (r.getStatus() != RoomStatus.DESOCUPADO) {
            throw new IllegalStateException("Limpeza só após DESOCUPADO");
        }
        r.setStatus(RoomStatus.EM_LIMPEZA);
        roomRepo.save(r);
        r.setStatus(RoomStatus.DISPONIVEL);
        return roomRepo.save(r);
    }
}
