package br.com.cleanarch.person_api.infra.gateways;

import org.springframework.stereotype.Component;

import br.com.cleanarch.person_api.Core.entities.Person;
import br.com.cleanarch.person_api.infra.Persistence.PersonEntity;

@Component
public class PersonEntityMapper {

    public PersonEntity toEntity (Person person){
        return new PersonEntity(person.id(), person.name(), person.Email(), person.cpfCnpj(),person.tipo());
        
    }

    public Person toPerson(PersonEntity entity){
        return new Person(entity.getId(), entity.getName(), entity.getEmail(), entity.getCpfCnpj(), entity.getTipo());
    }
    

}
