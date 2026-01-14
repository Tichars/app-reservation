package dio.acc.gof_patterns.repository;

import dio.acc.gof_patterns.domain.roomstate.Room;
import dio.acc.gof_patterns.domain.roomstate.RoomStatus;
import dio.acc.gof_patterns.domain.roomstate.RoomType;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long > {
    List<Room> findByTipoAndStatus(RoomType tipo, RoomStatus status);
    List<Room> findByStatus(RoomStatus status);
    Room findByNumero(String numero);

}
