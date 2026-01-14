package dio.acc.gof_patterns.domain;

import dio.acc.gof_patterns.domain.roomstate.Room;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Customer customer;

    @ManyToOne(optional = false)
    private Room room;

    private LocalDate checkinDate;
    private LocalDate checkoutDate;
    private LocalDateTime efetivadoEm; // quando a reserva foi criada

    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;

    private Boolean pago = Boolean.FALSE;
    private Double valorTotal;

}
