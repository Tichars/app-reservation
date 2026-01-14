package dio.acc.gof_patterns.service;

import dio.acc.gof_patterns.domain.*;
import dio.acc.gof_patterns.domain.roomstate.Room;
import dio.acc.gof_patterns.domain.roomstate.RoomStatus;
import dio.acc.gof_patterns.payment.PaymentFactory;
import dio.acc.gof_patterns.payment.PaymentStrategy;
import dio.acc.gof_patterns.repository.CustomerRepository;
import dio.acc.gof_patterns.repository.ReservationRepository;
import dio.acc.gof_patterns.repository.RoomRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

@Service
public class ReservationService {

    private static final LocalTime CHECKIN_TIME = LocalTime.of(13,0);
    private static final LocalTime CHECKOUT_TIME = LocalTime.of(12,0);

    private final ReservationRepository reservationRepo;
    private final RoomRepository roomRepo;
    private final CustomerRepository customerRepo;
    private final RoomService roomService;

    public ReservationService(ReservationRepository reservationRepo, RoomRepository roomRepo,
                              CustomerRepository customerRepo, RoomService roomService) {
        this.reservationRepo = reservationRepo;
        this.roomRepo = roomRepo;
        this.customerRepo = customerRepo;
        this.roomService = roomService;
    }

    @Transactional
    public Reservation reserve(Long customerId, Long roomId, LocalDate checkinDate,
                               LocalDate checkoutDate, PaymentMethod method) {
        if (!checkoutDate.isAfter(checkinDate)) {
            throw new IllegalArgumentException("Checkout precisa ser após check-in");
        }
        Room room = roomRepo.findById(roomId).orElseThrow();
        if (room.getStatus() != RoomStatus.DISPONIVEL) {
            throw new IllegalStateException("Quarto indisponível para reserva");
        }
        Customer customer = customerRepo.findById(customerId).orElseThrow();

        long nights = ChronoUnit.DAYS.between(checkinDate, checkoutDate);
        double total = nights * room.getDiaria();

        PaymentStrategy strategy = PaymentFactory.get(method);
        boolean aprovado = strategy.process(total);
        if (!aprovado) throw new IllegalStateException("Pagamento não aprovado");

        Reservation res = new Reservation();
        res.setCustomer(customer);
        res.setRoom(room);
        res.setCheckinDate(checkinDate);
        res.setCheckoutDate(checkoutDate);
        res.setEfetivadoEm(LocalDateTime.now());
        res.setPaymentMethod(method);
        res.setPago(true);
        res.setValorTotal(total);

        reservationRepo.save(res);
        roomService.block(roomId); // bloqueia ao reservar
        return res;
    }

    @Transactional
    public void checkin(Long reservationId) {
        Reservation res = reservationRepo.findById(reservationId).orElseThrow();
        // Simula janela de check-in
        LocalDateTime earliest = res.getCheckinDate().atTime(CHECKIN_TIME);
        if (LocalDateTime.now().isBefore(earliest)) {
            throw new IllegalStateException("Check-in antes das 13:00 não permitido");
        }
        roomService.occupy(res.getRoom().getId());
    }

    @Transactional
    public void checkout(Long reservationId) {
        Reservation res = reservationRepo.findById(reservationId).orElseThrow();
        // Simula janela de check-out
        LocalDateTime latest = res.getCheckoutDate().atTime(CHECKOUT_TIME);
        if (LocalDateTime.now().isBefore(latest)) {
            throw new IllegalStateException("Checkout só após as 12:00");
        }
        roomService.vacate(res.getRoom().getId());
    }

    @Transactional
    public void cleanRoom(Long roomId) {
        roomService.clean(roomId);
    }

}
