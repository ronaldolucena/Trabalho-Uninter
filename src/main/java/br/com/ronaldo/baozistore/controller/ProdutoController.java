package br.com.ronaldo.baozistore.controller;
import br.com.ronaldo.baozistore.model.Produto;
import br.com.ronaldo.baozistore.repository.ProdutoRepository;
import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/produtos")
public class ProdutoController {
 private final ProdutoRepository repo;
 public ProdutoController(ProdutoRepository repo){this.repo=repo;}
 @PostMapping public ResponseEntity<Produto> criar(@RequestBody Produto p){p.setId(null);return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(p));}
 @GetMapping public List<Produto> listar(){return repo.findAll();}
 @GetMapping("/{id}") public ResponseEntity<Produto> buscar(@PathVariable Long id){return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());}
 @PutMapping("/{id}") public ResponseEntity<Produto> atualizar(@PathVariable Long id,@RequestBody Produto d){return repo.findById(id).map(p->{p.setNome(d.getNome());p.setPreco(d.getPreco());p.setEstoque(d.getEstoque());return ResponseEntity.ok(repo.save(p));}).orElse(ResponseEntity.notFound().build());}
 @DeleteMapping("/{id}") public ResponseEntity<Void> excluir(@PathVariable Long id){if(!repo.existsById(id))return ResponseEntity.notFound().build();repo.deleteById(id);return ResponseEntity.noContent().build();}
}
