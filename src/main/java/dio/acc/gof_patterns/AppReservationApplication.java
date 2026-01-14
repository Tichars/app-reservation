package dio.acc.gof_patterns;

import dio.acc.gof_patterns.domain.roomstate.Room;
import dio.acc.gof_patterns.domain.roomstate.RoomType;
import dio.acc.gof_patterns.repository.RoomRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AppReservationApplication {

	public static void main(String[] args) {

		SpringApplication.run(AppReservationApplication.class, args);
	}
    @Bean
	CommandLineRunner seed(RoomRepository roomRepo) {
		return args -> {
			// 4 casal, 3 triplo, 3 single
			for (int i = 1; i <= 4; i++)
				roomRepo.save(makeRoom("C" + i, RoomType.CASAL, 180.0));
			for (int i = 1; i <= 3; i++)
				roomRepo.save(makeRoom("T" + i, RoomType.TRIPLO, 240.0));
			for (int i = 1; i <= 3; i++)
				roomRepo.save(makeRoom("S" + i, RoomType.SINGLE, 110.0));
		};
	}

	private Room makeRoom(String numero, RoomType tipo, Double diaria) {
		Room r = new Room();
		r.setNumero(numero);
		r.setTipo(tipo);
		r.setDiaria(diaria);
		return r;
	}
}
