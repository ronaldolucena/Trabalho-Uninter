package br.com.ronaldo.baozistore.repository;
import br.com.ronaldo.baozistore.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ClienteRepository extends JpaRepository<Cliente, Long> {}
