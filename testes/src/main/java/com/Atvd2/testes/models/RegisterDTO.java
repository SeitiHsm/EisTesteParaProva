package com.Atvd2.testes.models;

import com.Atvd2.testes.enums.UserRole;

public record RegisterDTO(String login, String password, UserRole role){

}
