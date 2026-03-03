package br.com.cleanarch.person_api.infra.controllers;

import org.springframework.stereotype.Component;

import br.com.cleanarch.person_api.Core.entities.Person;
import br.com.cleanarch.person_api.infra.Dtos.PersonDto;


@Component
public class PersonDtoMapper {
    

    public PersonDto toDto (Person person){
        return new PersonDto(person.name(),person.Email(),person.cpfCnpj(),person.tipo());
    }

    public Person toDomai(PersonDto personDto){

        return new Person(null, personDto.nome(),personDto.email(),personDto.cpfcnpj(),personDto.tipoPessoa());
    }
}
