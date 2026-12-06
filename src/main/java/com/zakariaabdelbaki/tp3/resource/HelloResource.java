package com.zakariaabdelbaki.tp3.resource;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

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
    public String hello(@PathParam("nom") String nom) {
        return "Hello, " + nom + "!";
    }
}
