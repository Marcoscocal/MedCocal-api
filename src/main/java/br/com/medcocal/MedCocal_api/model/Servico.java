
package br.com.medcocal.medcocal_api.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "servicos")
@Getter
@Setter
public class Servico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 150)
    private String nomeServico;

    @Column
    private Double preco;

    @Column
    private Integer duracaoMinutos;

    // Getter explícito para garantir o acesso ao ID
    public Long getId() {
        return id;
    }
}
