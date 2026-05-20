package io.github.gabrielmessiasdasilva.quarkussocial.rest;

import java.util.Set;

import jakarta.validation.Validator;

import io.github.gabrielmessiasdasilva.quarkussocial.domain.model.User;
import io.github.gabrielmessiasdasilva.quarkussocial.domain.repository.UserRepository;
import io.github.gabrielmessiasdasilva.quarkussocial.rest.dto.CreateUserRequest;
import io.github.gabrielmessiasdasilva.quarkussocial.rest.dto.ResponseError;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.validation.ConstraintViolation;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/users")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class UserResource {

    private final UserRepository repository;

    @Inject
    private final Validator validator;


    @Inject
    public UserResource(UserRepository repository, Validator validator){
        this.repository = repository;
        this.validator = validator;
    }

    @POST
    @Transactional
    public Response createUser(CreateUserRequest userRequest) {


        Set<ConstraintViolation<CreateUserRequest>> violations = validator.validate(userRequest);
        if (!violations.isEmpty()) {
            return   ResponseError.createFromValidation(violations).withStatusCode(ResponseError.UNPROCESSABLE_ENTITY_STATUS);

        }

        User user = new User();
        user.setAge(userRequest.getAge());
        user.setName(userRequest.getName());

        repository.persist(user);

        return Response
                .status(Response.Status.CREATED.getStatusCode())
                .entity(user)
                .build();
    }


    @GET
    public Response listAllUsers(){
        PanacheQuery<User> query = repository.findAll();
        return Response.ok(query.list()).build();
    }

    @DELETE
    @Transactional
    @Path("{id}")
    // /users/id
    public Response deleteUser(@PathParam("id") long id){
        User user = repository.findById(id);

        if(user != null){
            repository.delete(user);
                return Response.noContent().build();
        }
        return  Response.status(Response.Status.NOT_FOUND).build();

    }
    
    @PUT
    @Transactional

    @Path("{id}")
    public Response updateUser(@PathParam("id") long id, CreateUserRequest userData){
        User user = repository.findById(id);

        if (user != null){
            user.setName(userData.getName());
            user.setAge(userData.getAge());

            return Response.noContent().build();

        }
        return  Response.status(Response.Status.NOT_FOUND).build();
    }
}