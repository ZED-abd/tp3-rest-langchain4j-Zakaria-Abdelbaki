package com.zakariaabdelbaki.tp3.resource;

import com.zakariaabdelbaki.tp3.llm.LlmClient;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.json.Json;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@RequestScoped
@Path("/guide")
public class GuideTouristiqueResource {

    @Inject
    private LlmClient client;

    /**
     * Donne les endroits à visiter et le prix moyen d'un repas en devise locale.
     *
     * @param lieu nom de la ville ou du pays
     * @return le lieu reçu, en texte brut
     */
    @GET
    @Path("lieu/{ville_ou_pays}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response endroitsDeVisite(@PathParam("ville_ou_pays") String lieu,
                                    @QueryParam("nb") @DefaultValue("2") String nombre) {
        int nb;
        try {
            nb = Integer.parseInt(nombre);
        } catch (NumberFormatException e) {
            return erreur(Response.Status.BAD_REQUEST, "Le paramètre nb doit être un entier.");
        }
        if (nb < 1 || nb > 10) {
            return erreur(Response.Status.BAD_REQUEST, "Le paramètre nb doit être compris entre 1 et 10.");
        }
        return Response.ok(client.guide(nb, lieu)).build();
    }

    private Response erreur(Response.Status statut, String message) {
        return Response.status(statut).entity(Json.createObjectBuilder().add("erreur", message).build()).build();
    }
}
