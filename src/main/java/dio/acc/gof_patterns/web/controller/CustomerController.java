package dio.acc.gof_patterns.web.controller;

import dio.acc.gof_patterns.domain.Customer;
import dio.acc.gof_patterns.repository.CustomerRepository;
import dio.acc.gof_patterns.web.dto.CustomerDTO;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerRepository repo;
    public CustomerController(CustomerRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public CustomerDTO create(@RequestBody CustomerDTO dto) {
        Customer c = new Customer();
        c.setNome(dto.nome());
        c.setCpf(dto.cpf());
        c.setEmail(dto.email());
        c.setCell(dto.cell());
        Customer saved = repo.save(c);
        return new CustomerDTO(saved.getId(),
                saved.getNome(),
                saved.getCpf(),
                saved.getEmail(),
                saved.getCell());
    }

    @GetMapping
    public List<CustomerDTO> list() {
        return repo.findAll().stream()
                .map(c -> new CustomerDTO(c.getId(),
                        c.getNome(),
                        c.getCpf(),
                        c.getEmail(),
                        c.getCell()))
                .toList();
    }
}
