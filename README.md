
# 🏨 Sistema de Reservas de Hotel

Aplicação web em **Java com Spring Boot** para gerenciamento de reservas em um hotel com 10 quartos.  
O projeto segue **padrões GoF (Strategy e State)** e arquitetura em **camadas bem definidas** (Apresentação, Serviço, Domínio e Infraestrutura).  
Banco de dados em memória **H2** para persistência.

---

## ✨ Funcionalidades

- Cadastro de clientes
- Cadastro e gerenciamento de quartos
- Reservas com bloqueio automático do quarto
- Simulação de meios de pagamento (**Crédito, Débito, Pix**) usando **Strategy**
- Ciclo de vida do quarto (**State Pattern**):
    - DISPONÍVEL → BLOQUEADO → OCUPADO → DESOCUPADO → EM LIMPEZA → DISPONÍVEL
- Regras de check-in (13:00) e check-out (12:00)
- Valores de diárias:
    - Casal: R$ 180,00
    - Triplo: R$ 240,00
    - Single: R$ 110,00
- Um quarto só pode ser reservado se estiver **disponível**
- Check-in muda o quarto para **ocupado**
- Check-out muda o quarto para **desocupado**
- Limpeza só pode ocorrer após **desocupado**
- Após limpeza, o quarto volta a ficar **disponível**

---

## 🛠️ Tecnologias e Dependências

- **Spring Boot Starter Web** → APIs REST
- **Spring Boot Starter Data JPA** → Persistência com Hibernate
- **H2 Database** → Banco em memória
- **Spring Boot Starter Validation** → Validação de DTOs
- **Lombok** (opcional) → Redução de boilerplate
- **Spring Boot Starter Test** → JUnit 5 e Mockito

---






