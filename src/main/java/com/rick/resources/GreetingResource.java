package com.rick.resources;

import com.google.inject.Inject;
import com.rick.representation.Greeting;
import com.rick.service.GreetingService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Path("/greet")
@Produces(MediaType.APPLICATION_JSON)
public class GreetingResource {

    Logger log = LoggerFactory.getLogger(GreetingResource.class);

}
