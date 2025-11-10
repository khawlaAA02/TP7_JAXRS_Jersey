package ma.ws.jaxrs.controllers;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import ma.ws.jaxrs.entities.Compte;
import ma.ws.jaxrs.repositories.CompteRepository;

import java.util.List;

@Component
@Path("/banque")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RequiredArgsConstructor
public class CompteRestJaxRSAPI {

    private final CompteRepository compteRepository;

    @GET
    @Path("/comptes")
    public Response getComptes() {
        List<Compte> list = compteRepository.findAll();
        return Response.ok(list).build();
    }

    @GET
    @Path("/comptes/{id}")
    public Response getCompte(@PathParam("id") Long id) {
        return compteRepository.findById(id)
                .map(c -> Response.ok(c).build())
                .orElse(Response.status(Response.Status.NOT_FOUND).build());
    }

    @POST
    @Path("/comptes")
    public Response addCompte(Compte compte) {
        Compte saved = compteRepository.save(compte);
        return Response.status(Response.Status.CREATED).entity(saved).build();
    }

    @PUT
    @Path("/comptes/{id}")
    public Response updateCompte(@PathParam("id") Long id, Compte c) {
        return compteRepository.findById(id)
                .map(ex -> {
                    ex.setSolde(c.getSolde());
                    ex.setDateCreation(c.getDateCreation());
                    ex.setType(c.getType());
                    return Response.ok(compteRepository.save(ex)).build();
                })
                .orElse(Response.status(Response.Status.NOT_FOUND).build());
    }

    @DELETE
    @Path("/comptes/{id}")
    public Response deleteCompte(@PathParam("id") Long id) {
        if (!compteRepository.existsById(id)) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        compteRepository.deleteById(id);
        return Response.noContent().build();
    }
}
