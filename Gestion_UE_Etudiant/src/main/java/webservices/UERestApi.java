package webservices;

import entities.UniteEnseignement;
import metiers.UniteEnseignementBusiness;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
@Path("/ue")
public class UERestApi {
    //creer des instances mel UE business
    public UniteEnseignementBusiness helper =
            new UniteEnseignementBusiness();
    //methodes => web service => REST Api
    // chaque web service 3andou URI
    //bsh yraja3li les UE lkol l mawjoudin : getAllUEs
    @GET
    @Path("/list")
    @Produces(MediaType.APPLICATION_JSON)
   public Response getAll(){
       //liste bsh tkoun fl body mtaa response
       return Response.status(200)
               .entity(this.helper.getListeUE())
               .build();
   }

    @GET
    @Path("/{code}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getByCode(@PathParam("code") int code) {
        UniteEnseignement ue = helper.getUEByCode(code);
        if (ue != null) {
            return Response.ok(ue).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("UE not found")
                    .build();
        }
    }


    @POST
    @Path("/add")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addUE(UniteEnseignement ue) {
        boolean added = helper.addUniteEnseignement(ue);
        if (added) {
            return Response.status(Response.Status.CREATED)
                    .entity(ue)
                    .build();
        } else {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("UE not added")
                    .build();
        }
    }

    private String libelle; // champ manquant

    // getter et setter
    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }
    @GET
    @Path("/domaine/{domaine}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getByDomaine(@PathParam("domaine") String domaine) {
        return Response.ok(helper.getUEByDomaine(domaine)).build();
    }


    @GET
    @Path("/semestre/{semestre}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getBySemestre(@PathParam("semestre") int semestre) {
        return Response.ok(helper.getUEBySemestre(semestre)).build();
    }


    @DELETE
    @Path("/delete/{code}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response deleteUE(@PathParam("code") int code) {
        boolean deleted = helper.deleteUniteEnseignement(code);
        if (deleted) {
            return Response.ok("UE deleted").build();
        } else {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("UE not found")
                    .build();
        }
    }


    @PUT
    @Path("/update/{code}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateUE(@PathParam("code") int code, UniteEnseignement ue) {
        boolean updated = helper.updateUniteEnseignement(code, ue);
        if (updated) {
            return Response.ok(ue).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("UE not found")
                    .build();
        }
    }



}
