package br.edu.ifpb.pweb2.Pewebedois.model;

import br.edu.ifpb.pweb2.Pewebedois.validator.Matricula;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.ToString;
import java.util.List;

@Data
@Entity
public class Aluno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome é obrigatório")
    private String nome;

    private String fone;

    @NotBlank(message = "Matrícula é obrigatória")
    @Matricula // Nossa validação customizada
    @Column(unique = true)
    private String matricula;

    @NotBlank(message = "Login é obrigatório")
    @Column(unique = true)
    private String login;

    private String senha;

    @OneToMany(mappedBy = "interessado")
    @ToString.Exclude
    private List<Processo> processos;
}