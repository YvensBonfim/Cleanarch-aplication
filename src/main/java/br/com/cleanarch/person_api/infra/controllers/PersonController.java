package br.com.cleanarch.person_api.infra.controllers;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.cleanarch.person_api.Core.entities.Person;
import br.com.cleanarch.person_api.infra.Dtos.PersonDto;
import br.com.cleanarch.person_api.usecases.AllpersonUseCase;
import br.com.cleanarch.person_api.usecases.CreatePersonUseCase;
import lombok.AllArgsConstructor;



@RestController
@RequestMapping("api/person")
@AllArgsConstructor


public class PersonController{

    private final CreatePersonUseCase createPersonUseCase;
    private final PersonDtoMapper personDtoMapping;
    private  final  AllpersonUseCase allpersonUseCase;

    

      @PostMapping
    public PersonDto createPerson(@RequestBody PersonDto personDto){
            Person newPerson =   createPersonUseCase.execute(personDtoMapping.toDomai(personDto));
            return personDtoMapping.toDto(newPerson);
    }

    @GetMapping
    public List<PersonDto> obtainAll(){
      return allpersonUseCase.execute().stream().map(person -> personDtoMapping.toDto(person)).collect(Collectors.toList());

    }

}

  
    


