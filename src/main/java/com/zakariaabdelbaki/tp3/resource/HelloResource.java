package com.zakariaabdelbaki.tp3.resource;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/hello-world")
public class HelloResource {

    /**
     * Lit le prénom passé dans l'URL et l'affiche dans la salutation.
     *
     * @param nom le prénom reçu dans le chemin
     * @return la salutation incluant le prénom
     */
    @GET
    @Path("personnes/{nom}")
    @Produces(MediaType.TEXT_PLAIN)
    public Response hello(@PathParam("nom") String nom) {
        // return Response.ok("Hello, " + nom + "!").build();
        return Response.status(500).build();
    }
}
