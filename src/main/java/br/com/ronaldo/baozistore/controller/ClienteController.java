package br.com.ronaldo.baozistore.controller;
import br.com.ronaldo.baozistore.model.Cliente;
import br.com.ronaldo.baozistore.repository.ClienteRepository;
import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/clientes")
public class ClienteController {
 private final ClienteRepository repo;
 public ClienteController(ClienteRepository repo){this.repo=repo;}
 @PostMapping public ResponseEntity<Cliente> criar(@RequestBody Cliente c){c.setId(null); return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(c));}
 @GetMapping public List<Cliente> listar(){return repo.findAll();}
 @GetMapping("/{id}") public ResponseEntity<Cliente> buscar(@PathVariable Long id){return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());}
 @PutMapping("/{id}") public ResponseEntity<Cliente> atualizar(@PathVariable Long id,@RequestBody Cliente dados){return repo.findById(id).map(c->{c.setNome(dados.getNome());c.setClienteDesde(dados.getClienteDesde());return ResponseEntity.ok(repo.save(c));}).orElse(ResponseEntity.notFound().build());}
 @DeleteMapping("/{id}") public ResponseEntity<Void> excluir(@PathVariable Long id){if(!repo.existsById(id))return ResponseEntity.notFound().build();repo.deleteById(id);return ResponseEntity.noContent().build();}
}
