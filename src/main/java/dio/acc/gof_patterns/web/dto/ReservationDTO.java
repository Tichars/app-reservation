package dio.acc.gof_patterns.web.dto;

import java.time.LocalDate;


public record ReservationDTO(Long id,
                             LocalDate checkinDate,
                             LocalDate checkoutDate,
                             Double valorTotal,
                             String roomNumero,
                             String customerNome) { }


