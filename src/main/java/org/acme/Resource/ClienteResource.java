package org.acme.Resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.Model.Cliente;
import org.acme.Model.DTO.ClienteDTO;
import org.acme.Service.ClienteService;

import java.awt.*;
import java.sql.SQLException;
import java.util.List;

@Path("/clientes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ClienteResource {
    @Inject
    ClienteService clienteService;

    @GET
    public Response listar(){
        try{
            List<Cliente> listaCliente = clienteService.listar();
            return Response.status(Response.Status.OK).entity(listaCliente).build();
        }catch (SQLException e){
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).
            entity("Erro de Conexão com a Base De Dados").build();
        }
    }

    @POST
    public Response criar (ClienteDTO clienteDTO){
        try{
            clienteService.inserir(clienteDTO);
            return Response.status(Response.Status.CREATED)
                    .entity("Criado com Sucesso").build();

        } catch (SQLException e) {//erro de conexão com a base
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erro com a base de dados").build();
        }
        catch (IllegalArgumentException e) { //erro de dados na validação
            return Response.status(422).entity(e.getMessage()).build();
        }
    }

    /*@DELETE
    @Path("/deletar")
    public Response deletarJson (int id){
 try{
            clienteService.remove(id);
            return Response.status(Response.Status.OK).entity("Dado removido").build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(e.getMessage()).build();
        }catch (IllegalArgumentException e)
        {
            return Response.status(422).entity(e.getMessage()).build();
        }catch (RuntimeException e){
            return Response.status(Response.Status.CONFLICT)
                    .entity(e.getMessage()).build();
        }
    }
*/
    @DELETE
    @Path("/{id}")
    public Response deletar (@PathParam("id") int id){
        try{
            clienteService.remove(id);
            return Response.status(Response.Status.OK).entity("Dado removido").build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(e.getMessage()).build();
        }catch (IllegalArgumentException e)
        {
            return Response.status(422).entity(e.getMessage()).build();
        }catch (RuntimeException e){
            return Response.status(Response.Status.CONFLICT)
                    .entity(e.getMessage()).build();
        }
    }
    @PUT
    @Path("/{id}")
    public Response atualizar(@PathParam("id") int id, ClienteDTO clienteDTO) {
        try {
            clienteService.atualizar(id, clienteDTO);
            return Response.status(Response.Status.OK)
                    .entity("Cliente com id" + id + "atualizado").build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(e.getMessage()).build();
        } catch (IllegalArgumentException e) {
        return Response.status(422).entity(e.getMessage()).build();
        }
    }
}
