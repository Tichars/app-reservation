package dio.acc.gof_patterns.web.dto;


import dio.acc.gof_patterns.domain.roomstate.RoomStatus;
import dio.acc.gof_patterns.domain.roomstate.RoomType;

public record RoomDTO(Long id, String numero,
                      RoomType tipo,
                      RoomStatus status,
                      Double diaria) { }


