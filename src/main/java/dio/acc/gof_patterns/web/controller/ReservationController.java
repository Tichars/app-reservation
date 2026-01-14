package dio.acc.gof_patterns.web.controller;

import dio.acc.gof_patterns.domain.Reservation;
import dio.acc.gof_patterns.service.ReservationService;
import dio.acc.gof_patterns.web.dto.ReservationDTO;
import dio.acc.gof_patterns.web.dto.ReservationRequest;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/reservations")
public class ReservationController {
    private final ReservationService service;
    public ReservationController(ReservationService service) { this.service = service; }

    @PostMapping
    public ReservationDTO reserve(@RequestBody ReservationRequest req) {
        Reservation res = service.reserve(req.customerId(), req.roomId(),
                req.checkinDate(), req.checkoutDate(), req.paymentMethod());
        return new ReservationDTO(res.getId(), res.getCheckinDate(), res.getCheckoutDate(),
                res.getValorTotal(), res.getRoom().getNumero(), res.getCustomer().getNome());
    }

    @PostMapping("/{id}/checkin")
    public void checkin(@PathVariable Long id) { service.checkin(id); }

    @PostMapping("/{id}/checkout")
    public void checkout(@PathVariable Long id) { service.checkout(id); }

    @PostMapping("/rooms/{roomId}/clean")
    public void clean(@PathVariable Long roomId) { service.cleanRoom(roomId); }
}


