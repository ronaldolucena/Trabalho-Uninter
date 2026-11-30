package br.com.ronaldo.baozistore.dto;
public class PedidoRequest {
 private Long clienteId; private Long produtoId; private Integer quantidade;
 public Long getClienteId(){return clienteId;} public void setClienteId(Long v){clienteId=v;}
 public Long getProdutoId(){return produtoId;} public void setProdutoId(Long v){produtoId=v;}
 public Integer getQuantidade(){return quantidade;} public void setQuantidade(Integer v){quantidade=v;}
}
