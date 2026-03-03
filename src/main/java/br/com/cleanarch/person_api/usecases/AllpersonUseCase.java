package br.com.cleanarch.person_api.usecases;

import java.util.List;

import br.com.cleanarch.person_api.Core.entities.Person;

public interface AllpersonUseCase {


    public List<Person> execute();

}
