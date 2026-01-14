package dio.acc.gof_patterns.repository;

import dio.acc.gof_patterns.domain.Reservation;
import dio.acc.gof_patterns.domain.roomstate.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByRoom(Room room);
}


