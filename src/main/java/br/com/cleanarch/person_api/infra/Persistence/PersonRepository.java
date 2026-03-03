package br.com.cleanarch.person_api.infra.Persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<PersonEntity, Long> {

    PersonEntity findByCpfCnpj(String cpfCnpj);
    
}
