package com.rick.resources;

import com.rick.constant.ApiResponse;
import com.rick.dto.UserDTO;
import com.rick.service.UserService;
import io.dropwizard.hibernate.UnitOfWork;
import lombok.RequiredArgsConstructor;

import javax.validation.Valid;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
@RequiredArgsConstructor(onConstructor_ = {@com.google.inject.Inject})
public class UserResource {

    private final UserService userService;

    @GET
    @Path("/{id}")
    @UnitOfWork(readOnly = true)
    public ApiResponse<UserDTO> getUser(@PathParam("id") Long id) {
        return ApiResponse.success(userService.getUserById(id));
    }

    @POST
    @UnitOfWork
    public ApiResponse<UserDTO> create(@Valid UserDTO userDTO) {
        UserDTO created = userService.create(userDTO);
        return ApiResponse.success(created);
    }

    @PUT
    @Path("/{id}")
    @UnitOfWork
    public ApiResponse<UserDTO> update(@PathParam("id") Long id, @Valid UserDTO userDTO) {
        UserDTO updated = userService.update(id, userDTO);
        return ApiResponse.success(updated);

    }

    @GET
    @UnitOfWork(readOnly = true)
    public ApiResponse<List<UserDTO>> listAll(
            @QueryParam("page") @DefaultValue("1") int page, // 页码，默认值1
            @QueryParam("size") @DefaultValue("10") int size
    ) {
        List<UserDTO> list = userService.listAll(page, size);
        return ApiResponse.success(list);

    }
}
