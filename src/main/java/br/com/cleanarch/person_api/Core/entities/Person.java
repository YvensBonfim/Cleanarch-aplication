package br.com.cleanarch.person_api.Core.entities;


public record Person (Long id, String name, String Email, String cpfCnpj, EnumTipoPessoa tipo) {

}
