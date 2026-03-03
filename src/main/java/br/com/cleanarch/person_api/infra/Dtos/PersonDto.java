package br.com.cleanarch.person_api.infra.Dtos;

import br.com.cleanarch.person_api.Core.entities.EnumTipoPessoa;

public record PersonDto (String nome, String email, String cpfcnpj, EnumTipoPessoa tipoPessoa){}



