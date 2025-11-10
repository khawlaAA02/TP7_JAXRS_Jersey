package ma.ws.jaxrs.controllers;

import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Configuration;
import ma.ws.jaxrs.controllers.CompteRestJaxRSAPI;

@Configuration
public class JerseyConfig extends ResourceConfig {
    public JerseyConfig() {
        // Enregistre explicitement ta ressource
        register(CompteRestJaxRSAPI.class);
        // ou packages("ma.ws.jaxrs.controllers");
    }
}