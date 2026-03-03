package br.com.cleanarch.person_api.usecases;

import br.com.cleanarch.person_api.Core.entities.Person;
import br.com.cleanarch.person_api.Core.entities.Gateways.PersonGateway;
import br.com.cleanarch.person_api.Core.exceptions.*;




public class CreatePersonUseCaseImpl implements CreatePersonUseCase {

    private final PersonGateway personGateway;


     public CreatePersonUseCaseImpl(PersonGateway personGateway) {

        this.personGateway = personGateway;
    }

    
  

 

@Override
  public Person execute (Person person){
    Person personexist = personGateway.findbyCpfCnpj(person.cpfCnpj());
    if (personexist!=null) {
      throw new BusinessException ("já existe uma pessoa com esse documento cadastrado");
      
    }
    return personGateway.createPerson(person);

   
  }}
