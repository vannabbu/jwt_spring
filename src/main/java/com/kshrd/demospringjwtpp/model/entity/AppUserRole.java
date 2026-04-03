package com.kshrd.demospringjwtpp.model.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppUserRole {
    private int userId;
    private int roleId;
}
