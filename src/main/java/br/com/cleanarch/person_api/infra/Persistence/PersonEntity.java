package br.com.cleanarch.person_api.infra.Persistence;


import br.com.cleanarch.person_api.Core.entities.EnumTipoPessoa;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;


@AllArgsConstructor
@Entity
@Data
@Table(name = "tb_Person")

public class PersonEntity {

    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private String email;
    private String cpfCnpj;
    @Enumerated(EnumType.STRING)
    private EnumTipoPessoa tipo;


    public PersonEntity() {
    }

    
    
}
