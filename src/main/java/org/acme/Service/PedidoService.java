package org.acme.Service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.acme.Model.Cliente;
import org.acme.Model.DTO.PedidoClienteDTO;
import org.acme.Model.DTO.PedidoDTO;
import org.acme.Repository.ClienteRepository;
import org.acme.Repository.PedidoRepository;

import java.sql.SQLException;
import java.util.List;

@ApplicationScoped
public class PedidoService {
    @Inject
    PedidoRepository pedidoRepository;
    @Inject
    ClienteRepository clienteRepository;
    public void inserir (PedidoDTO pedidoDTO) throws SQLException {
    validacao(pedidoDTO);
    pedidoRepository.inserir(pedidoDTO);

    }

    public void  validacao (PedidoDTO pedidoDTO) throws SQLException {
        if (clienteExiste(pedidoDTO.getCliente_id())) {
            if (!clienteExiste(pedidoDTO.getCliente_id())) {
            throw new  IllegalArgumentException("Cliente nao Existe");
            }
        }

    }
        public boolean clienteExiste(int id) throws SQLException {
                List<Cliente> c =clienteRepository.listar();
                return c.contains(id);

         }

    public List<PedidoClienteDTO> listar() throws SQLException {
        return pedidoRepository.relatorio();
    }
    }

