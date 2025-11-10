package org.acme.Service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.acme.Model.Cliente;
import org.acme.Model.DTO.ClienteDTO;
import org.acme.Repository.ClienteRepository;

import java.sql.SQLException;
import java.util.List;

@ApplicationScoped
public class ClienteService {
    @Inject
    ClienteRepository clienteRepository;

    public void inserir(ClienteDTO cliente) throws SQLException {
        //validação
        validacao(cliente);
        clienteRepository.inserir(cliente);
    }

    public List<Cliente> listar() throws SQLException {
       return clienteRepository.listar();
    }

    public void remove (int id)throws SQLException,IllegalArgumentException,RuntimeException {
        if (id < 0){
            throw new IllegalArgumentException("Id menor do que 0");
        }
       //tratamento adicional
       // Caso o cliente tenha realizado algum pedido
       //Caso sua tabela não tenha ligação com outra isso não precisa
        else if (clienteRepository.verificaID(id)){
            throw new RuntimeException("ID repetido");
        }
        clienteRepository.remover(id);
    }

    public void atualizar (int id, ClienteDTO clienteDTO)throws SQLException,IllegalArgumentException{
        validacao(clienteDTO);
        if (id<=0)
        {
            throw new IllegalArgumentException("ID menor do que 1");
        }
        clienteRepository.atualizar(id,clienteDTO);
    }

    public void validacao(ClienteDTO cliente){
        if (cliente==null|| cliente.getNome().isEmpty() ){
            throw new IllegalArgumentException("Nome incorreto");
        }
        if (cliente==null|| cliente.getEmail().isEmpty() ){
            throw new IllegalArgumentException("Email incorreto");
        }
    }


}
