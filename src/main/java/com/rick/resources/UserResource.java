package com.rick.resources;

import com.rick.constant.ApiResponse;
import com.rick.service.UserService;

import javax.inject.Inject;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
public class UserResource {

    private final UserService userService;

    @Inject
    public UserResource(UserService userService) {
        this.userService = userService;
    }

    @GET
    @Path("/{id}")
    public ApiResponse<String> getUser(@PathParam("id") Long id) {
        String result = userService.getUserById(id)+"";
        return ApiResponse.success(result);
    }
}
