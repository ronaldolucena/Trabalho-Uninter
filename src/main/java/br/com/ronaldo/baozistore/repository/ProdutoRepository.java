package br.com.ronaldo.baozistore.repository;
import br.com.ronaldo.baozistore.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProdutoRepository extends JpaRepository<Produto, Long> {}
