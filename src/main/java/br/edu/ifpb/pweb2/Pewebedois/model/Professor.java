package br.edu.ifpb.pweb2.Pewebedois.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank; // <--- FALTAVA ESSA LINHA
import lombok.Data;
import lombok.ToString;
import java.util.List;

@Data
@Entity
public class Professor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome é obrigatório")
    private String nome;

    private String fone;
    private String matricula;

    @NotBlank(message = "Login é obrigatório")
    @Column(unique = true)
    private String login;

    private String senha;

    private boolean coordenador;

    @ManyToMany(mappedBy = "membros")
    @ToString.Exclude
    private List<Colegiado> colegiados;

    @OneToMany(mappedBy = "relator")
    @ToString.Exclude
    private List<Processo> processosRelator;
}