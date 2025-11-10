package org.acme.Model.DTO;

public class PedidoClienteDTO {
    private int id;
    private String descricao;
    private double valorTotal;
    private int idcliente;
    private String clienteNome;
    private String clienteEmail;

    public PedidoClienteDTO() {
    }

    public PedidoClienteDTO(int id,String descricao, double valorTotal,int idcliente,String clienteNome,String clienteEmail) {
        this.clienteEmail = clienteEmail;
        this.clienteNome = clienteNome;
        this.idcliente = idcliente;
        this.valorTotal = valorTotal;
        this.descricao = descricao;
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public int getIdcliente() {
        return idcliente;
    }

    public void setIdcliente(int idcliente) {
        this.idcliente = idcliente;
    }

    public String getClienteNome() {
        return clienteNome;
    }

    public void setClienteNome(String clienteNome) {
        this.clienteNome = clienteNome;
    }

    public String getClienteEmail() {
        return clienteEmail;
    }

    public void setClienteEmail(String clienteEmail) {
        this.clienteEmail = clienteEmail;
    }
}
