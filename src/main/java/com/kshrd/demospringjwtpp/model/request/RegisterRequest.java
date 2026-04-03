package com.kshrd.demospringjwtpp.model.request;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequest {

    @Schema(defaultValue = "vanna")
    private String fullName ;

    @Schema(defaultValue = "vanna@gmail.com")
    private String email ;

    @Schema(defaultValue = "123")
    private String password ;


}
