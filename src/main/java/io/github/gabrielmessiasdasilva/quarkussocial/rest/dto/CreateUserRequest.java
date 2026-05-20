package io.github.gabrielmessiasdasilva.quarkussocial.rest.dto;

import io.smallrye.common.constraint.NotNull;
import jakarta.validation.constraints.NotBlank;

import lombok.Data;



@Data
public class CreateUserRequest {

    @NotBlank(message = "Name requerido")
    private String name;

    @NotNull
    private Integer age;


}
