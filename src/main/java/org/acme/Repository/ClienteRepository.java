package org.acme.Repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.acme.Model.Cliente;
import org.acme.Model.DTO.ClienteDTO;

import javax.sql.DataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


@ApplicationScoped
public class ClienteRepository {
    @Inject
    DataSource dataSource;
//nossa classe de inserção de dados na base Cliente
    public void inserir (ClienteDTO cliente) throws SQLException{
       String sql = "insert into clientes(nome,email) values (?,?)";
        try(Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql))
        {
            ps.setString(1, cliente.getNome());
            ps.setString(2, cliente.getEmail());
            ps.executeUpdate();
        }
    }

    public List<Cliente> listar () throws SQLException {
        String sql ="Select * from Clientes Order by ID";//saída ordenada
        try(Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql) ){
            ResultSet rs = ps.executeQuery();//lista
            List<Cliente>listaCliente = new ArrayList<>();
            while(rs.next()){
            //recuperando cliente pelo construtor
                Cliente cliente = new Cliente(rs.getInt(1),
                                    rs.getString(2),
                                    rs.getString(3));
            //Adicionando cliente na lista
                listaCliente.add(cliente);
            }
            return listaCliente;
        }
    }

    public void remover (int id) throws SQLException{
        String sql ="Delete from Clientes where id = ?";
        try( Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1,id);
            int linhasAfetadas = ps.executeUpdate();
            if (linhasAfetadas==0){
                throw new IllegalArgumentException("Não deletou");
            }
        }
    }

    public boolean verificaID(int id)throws SQLException{
        String sql ="Select count(*) from Pedidos where id = ?";
        try(Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            //tem proximo elemento? e se tem é maior que 0
            return (rs.next() && rs.getInt(1)>0);
        }

    }

    public void atualizar(int id , ClienteDTO clienteDTO)throws SQLException{
    String sql = "Update Cliente Set Nome = ? Email = ? where id = ?";
    try(Connection con = dataSource.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)){
        ps.setString(1,clienteDTO.getNome());
        ps.setString(2,clienteDTO.getEmail());
        ps.setInt(3,id);
        int linhasAfetadas = ps.executeUpdate();
        if (linhasAfetadas==0){
            throw new SQLException("sql não removeu dados");
        }

    }
    }

}
