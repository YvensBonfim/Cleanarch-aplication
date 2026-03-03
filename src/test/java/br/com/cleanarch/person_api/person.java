package br.com.cleanarch.person_api;

public record person( Long id, String name,String email,String cpfCnpj,EnumTipoPessoa tipo) {

}
