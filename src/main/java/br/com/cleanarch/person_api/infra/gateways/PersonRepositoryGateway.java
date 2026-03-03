package br.com.cleanarch.person_api.infra.gateways;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import br.com.cleanarch.person_api.Core.entities.Person;
import br.com.cleanarch.person_api.Core.entities.Gateways.PersonGateway;
import br.com.cleanarch.person_api.infra.Persistence.PersonEntity;
import br.com.cleanarch.person_api.infra.Persistence.PersonRepository;
import lombok.RequiredArgsConstructor;


@Component
@RequiredArgsConstructor
public class PersonRepositoryGateway implements PersonGateway {

    private final PersonRepository personRepository;
    private final PersonEntityMapper entitymapper;

    @Override
    public Person createPerson(Person person) {
    
    PersonEntity entity = entitymapper.toEntity(person);
    PersonEntity newPerson = personRepository.save(entity);
    return entitymapper.toPerson(newPerson);
    
    }

    @Override
    public Person findbyCpfCnpj(String cpfCnpj) {
        
      PersonEntity entity = personRepository.findByCpfCnpj(cpfCnpj);
      if (entity== null) {
        return null;
        
      }
       return entitymapper.toPerson(entity);
    }

    @Override
    public List<Person> obtainAllPerson() {
      
      return personRepository.findAll().stream().map(entity -> entitymapper.toPerson(entity)).collect(Collectors.toList());
    }
    

}
