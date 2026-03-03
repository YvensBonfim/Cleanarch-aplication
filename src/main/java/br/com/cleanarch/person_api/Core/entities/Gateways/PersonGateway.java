package br.com.cleanarch.person_api.Core.entities.Gateways;

import java.util.List;

import br.com.cleanarch.person_api.Core.entities.Person;

public interface PersonGateway {


    Person createPerson (Person person);

    Person findbyCpfCnpj(String cpfCnpj);

    List<Person> obtainAllPerson();

    
    
}
