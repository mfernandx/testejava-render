package org.acme.Resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.Model.Cliente;
import org.acme.Model.DTO.PedidoClienteDTO;
import org.acme.Model.DTO.PedidoDTO;
import org.acme.Service.PedidoService;

import java.sql.SQLException;
import java.util.List;

@Path("/Pedido")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PedidoResource {
    @Inject
    PedidoService pedidoService;

    @GET
    public Response listar(){
        try{
            List<PedidoClienteDTO> listaCliente = pedidoService.listar();
            return Response.status(Response.Status.OK).entity(listaCliente).build();
        }catch (SQLException e){
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).
                    entity("Erro de Conexão com a Base De Dados").build();
        }
    }

    @POST
    public Response inserir (PedidoDTO pedidoDTO){
        try{
            pedidoService.inserir(pedidoDTO);
            return Response.status(Response.Status.CREATED)
                    .entity("Funcionou").build();
        }catch (SQLException e){
            return Response.status((Response.Status.INTERNAL_SERVER_ERROR)).entity("Falha ao conectar na base").build();
        }catch (IllegalArgumentException e){
            return Response.status(422).entity("Falha ao conectar na base").build();
        }


    }
}
