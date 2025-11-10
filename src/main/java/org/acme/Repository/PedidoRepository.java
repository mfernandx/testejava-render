package org.acme.Repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.acme.Model.Cliente;
import org.acme.Model.DTO.PedidoClienteDTO;
import org.acme.Model.DTO.PedidoDTO;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class PedidoRepository {
    @Inject
    DataSource dataSource;


    public void inserir(PedidoDTO pedidoDTO) throws SQLException {
        String sql = "insert into Pedido(DESCRICAO,VALOR_TOTAL,CLIENTE_ID)" +
                "        values (?,?,?)";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql))
        {
            ps.setString(1, pedidoDTO.getDescricao());
            ps.setDouble(2, pedidoDTO.getValorTotal());
            ps.setInt(3, pedidoDTO.getCliente_id());
            ps.executeUpdate();
        }

    }
    public List<PedidoClienteDTO> relatorio () throws SQLException {
        String sql ="""
    Select p.id as pedido_id, p.descricao, p.valor_total,c.id as Cliente_id,
    c.nome, c.email from pedidos p join clientes c on c.id=cliente_id
    order by p.id""";//saída ordenada
        try(Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql) ){
            ResultSet rs = ps.executeQuery();//lista
            List<PedidoClienteDTO>listaCliente = new ArrayList<>();
            while(rs.next()){
                //recuperando cliente pelo construtor
                PedidoClienteDTO relatorio = new PedidoClienteDTO(
                        rs.getInt("pedido_ID"),
                        rs.getString("Descricao"),
                        rs.getDouble("Valor_total"),
                rs.getInt("Cliente_ID"),
                rs.getString("Nome"),
                rs.getString("Email"));


                //Adicionando cliente na lista
                listaCliente.add(relatorio);
            }
            return listaCliente;
        }

    }

}