package dio.acc.gof_patterns.web.dto;

public record CustomerDTO(Long id,
                          String nome,
                          String cpf,
                          String email,
                          String cell) { }
