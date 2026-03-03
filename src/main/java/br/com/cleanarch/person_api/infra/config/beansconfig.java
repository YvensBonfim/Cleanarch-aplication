package br.com.cleanarch.person_api.infra.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import br.com.cleanarch.person_api.Core.entities.Gateways.PersonGateway;
import br.com.cleanarch.person_api.usecases.AllpersonUseCase;
import br.com.cleanarch.person_api.usecases.AllpersonUseCaseImpl;
import br.com.cleanarch.person_api.usecases.CreatePersonUseCase;
import br.com.cleanarch.person_api.usecases.CreatePersonUseCaseImpl;



@Configuration
public class beansconfig {

    private final AllpersonUseCase allpersonUseCase;

    beansconfig(AllpersonUseCase allpersonUseCase) {
        this.allpersonUseCase = allpersonUseCase;
    }

        @Bean
    public CreatePersonUseCase createPersonUseCase (PersonGateway personGateway){
        return new CreatePersonUseCaseImpl(personGateway);
    }
        @Bean
    public AllpersonUseCase allpersonUseCase (PersonGateway personGateway){
        return new AllpersonUseCaseImpl(personGateway);
    }
    
    

}
