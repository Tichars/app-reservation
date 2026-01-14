package dio.acc.gof_patterns.domain.roomstate;

import dio.acc.gof_patterns.domain.Reservation;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;


@Getter
@Setter
@Entity
public class Room {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String numero;

    @Enumerated(EnumType.STRING)
    private RoomType tipo;

    @Enumerated(EnumType.STRING)
    private RoomStatus status = RoomStatus.DISPONIVEL;

    private Double diaria;

    @OneToMany(mappedBy = "room")
    private Set<Reservation> reservas;

}


