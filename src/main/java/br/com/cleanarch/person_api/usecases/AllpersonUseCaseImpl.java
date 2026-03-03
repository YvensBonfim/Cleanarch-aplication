package br.com.cleanarch.person_api.usecases;

import java.util.List;

import br.com.cleanarch.person_api.Core.entities.Person;
import br.com.cleanarch.person_api.Core.entities.Gateways.PersonGateway;





public class AllpersonUseCaseImpl implements AllpersonUseCase {

  private final PersonGateway personGateway;


  public AllpersonUseCaseImpl(PersonGateway personGateway){this.personGateway=personGateway;}


  @Override
  public List<Person> execute(){
    return personGateway.obtainAllPerson();
     
    
  }





  }
