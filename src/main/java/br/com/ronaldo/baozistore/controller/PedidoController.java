package br.com.ronaldo.baozistore.controller;
import br.com.ronaldo.baozistore.dto.PedidoRequest;
import br.com.ronaldo.baozistore.model.*; import br.com.ronaldo.baozistore.repository.*;
import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/pedidos")
public class PedidoController {
 private final PedidoRepository pedidos; private final ClienteRepository clientes; private final ProdutoRepository produtos;
 public PedidoController(PedidoRepository p,ClienteRepository c,ProdutoRepository pr){pedidos=p;clientes=c;produtos=pr;}
 @PostMapping public ResponseEntity<?> criar(@RequestBody PedidoRequest r){
  if(r.getQuantidade()==null || r.getQuantidade()<1)return ResponseEntity.badRequest().body("A quantidade deve ser maior que zero.");
  var c=clientes.findById(r.getClienteId()); var p=produtos.findById(r.getProdutoId());
  if(c.isEmpty() || p.isEmpty())return ResponseEntity.badRequest().body("Cliente ou produto não encontrado.");
  Pedido pedido=new Pedido();pedido.setCliente(c.get());pedido.setProduto(p.get());pedido.setQuantidade(r.getQuantidade());
  return ResponseEntity.status(HttpStatus.CREATED).body(pedidos.save(pedido));
 }
 @GetMapping public List<Pedido> listar(){return pedidos.findAll();}
 @GetMapping("/{id}") public ResponseEntity<Pedido> buscar(@PathVariable Long id){return pedidos.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());}
 @PutMapping("/{id}") public ResponseEntity<?> atualizar(@PathVariable Long id,@RequestBody PedidoRequest r){
  var atual=pedidos.findById(id);var c=clientes.findById(r.getClienteId());var p=produtos.findById(r.getProdutoId());
  if(atual.isEmpty())return ResponseEntity.notFound().build();
  if(c.isEmpty()||p.isEmpty()||r.getQuantidade()==null||r.getQuantidade()<1)return ResponseEntity.badRequest().body("Informe cliente, produto existentes e quantidade maior que zero.");
  Pedido x=atual.get();x.setCliente(c.get());x.setProduto(p.get());x.setQuantidade(r.getQuantidade());return ResponseEntity.ok(pedidos.save(x));
 }
 @DeleteMapping("/{id}") public ResponseEntity<Void> excluir(@PathVariable Long id){if(!pedidos.existsById(id))return ResponseEntity.notFound().build();pedidos.deleteById(id);return ResponseEntity.noContent().build();}
}
