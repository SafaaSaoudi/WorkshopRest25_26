package ressourcesRest;

import entities.UniteEnseignement;
import metiers.UniteEnseignementBusiness;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

@Path("UE")
public class UERessources {

    public static  UniteEnseignementBusiness UEB= new UniteEnseignementBusiness();
    @POST
    //@Consumes("application/xml")
    @Consumes(MediaType.APPLICATION_XML)
    public Response ajouterUE(UniteEnseignement ue) {
        if (UEB.addUniteEnseignement(ue))
            return Response.status(Response.Status.CREATED).build();

        return Response.status(Response.Status.NOT_ACCEPTABLE).build();
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response listUE() {
        List<UniteEnseignement> ul = UEB.getListeUE();
        if(ul.isEmpty())
        {  return Response.status(Response.Status.NO_CONTENT).build();}
       else{ return Response.status(Response.Status.OK).entity(ul).build();
    }}

    @GET
    @Path("s")
    @Produces(MediaType.APPLICATION_JSON)
    public Response aficherUEparSem( @QueryParam("semestre") int s){

        List<UniteEnseignement> ueList = UEB.getUEBySemestre(s);
        if(ueList.isEmpty())
        {return Response.status(Response.Status.NO_CONTENT).build();}
        else
        {return Response.status(Response.Status.OK).entity(ueList).build();}
    }


    @DELETE
    @Path("{code}")
    public Response deleteUE( @PathParam("code") int code){

        if(UEB.deleteUniteEnseignement(code)){
            return Response.status(Response.Status.OK).build();
        }
        else{return Response.status(Response.Status.NOT_FOUND).build();}
    }

    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.TEXT_PLAIN)
    @Path("{code}")
    public Response updateUE(@PathParam("code") int code, UniteEnseignement ue) {

        if (UEB.updateUniteEnseignement(code, ue)) {
            return Response.status(Response.Status.OK).entity("Success").build();
        } else{
            return Response.status(Response.Status.NOT_FOUND).entity("echec").build();
        }
    }
}
