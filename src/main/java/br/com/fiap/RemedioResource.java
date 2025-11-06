package br.com.fiap;


import br.com.fiap.beans.Remedio;
import br.com.fiap.bo.RemedioBO;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;

import java.sql.SQLException;
import java.util.ArrayList;

@Path("/remedio")
public class RemedioResource {

    RemedioBO remedioBO = new RemedioBO();


    // Selecionar
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public ArrayList<Remedio> selecionarRs() throws SQLException, ClassNotFoundException {
       return  (ArrayList<Remedio>) remedioBO.selecionarBo();
    }

    //Inserir
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response inserirRs(Remedio remedio, @Context UriInfo uriInfo ) throws SQLException, ClassNotFoundException {
        remedioBO.inserirBo(remedio);
        UriBuilder builder = uriInfo.getAbsolutePathBuilder();
        builder.path(Integer.toString(remedio.getCodigo()));
        return Response.created(builder.build()).build();
    }

    //Deletar
    @DELETE
    @Path("{/codigo}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response deletarRs(@PathParam("codigo") int codigo) throws SQLException, ClassNotFoundException {
        remedioBO.deletarBo(codigo);
        return Response.ok().build();
    }

    //Atualizar
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    public Response atualizarRs(Remedio remedio, @PathParam("rm") int rm) throws SQLException, ClassNotFoundException {
     remedioBO.atualizarBo(remedio);
     return Response.ok().build();
    }

}
