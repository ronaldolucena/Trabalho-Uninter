package br.com.ronaldo.baozistore.repository;
import br.com.ronaldo.baozistore.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PedidoRepository extends JpaRepository<Pedido, Long> {}
