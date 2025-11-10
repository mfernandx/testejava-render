package org.acme.Model.DTO;

public class PedidoDTO {
    private String descricao;
    private double valorTotal;
    private int cliente_id;

    public PedidoDTO() {
    }

    public PedidoDTO(String descricao, double valorTotal, int cliente_id) {
        this.descricao = descricao;
        this.valorTotal = valorTotal;
        this.cliente_id = cliente_id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public int getCliente_id() {
        return cliente_id;
    }

    public void setCliente_id(int cliente_id) {
        this.cliente_id = cliente_id;
    }
}
