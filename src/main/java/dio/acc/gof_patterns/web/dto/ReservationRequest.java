package dio.acc.gof_patterns.web.dto;

import dio.acc.gof_patterns.domain.PaymentMethod;
import java.time.LocalDate;

public record ReservationRequest(Long customerId,
                                 Long roomId,
                                 LocalDate checkinDate,
                                 LocalDate checkoutDate,
                                 PaymentMethod paymentMethod) { }
