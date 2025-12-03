package br.edu.ifpb.pweb2.Pewebedois.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;
import java.time.LocalDate;
import java.util.List;

@Data
@Entity
public class Processo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numero;
    private LocalDate dataRecepcao;
    private LocalDate dataDistribuicao;
    private LocalDate dataParecer;

    @Column(columnDefinition = "TEXT")
    private String textoRequerimento; // REQFUNC 1: Texto do pedido

    @Lob
    private byte[] parecer;

    @Enumerated(EnumType.STRING)
    private TipoDecisao decisaoRelator;

    private String status; // CRIADO, DISTRIBUIDO, EM_PAUTA, JULGADO

    @ManyToOne
    @JoinColumn(name = "aluno_id")
    private Aluno interessado;

    @ManyToOne
    @JoinColumn(name = "assunto_id")
    private Assunto assunto;

    @ManyToOne
    @JoinColumn(name = "relator_id")
    private Professor relator;

    @ManyToOne
    @JoinColumn(name = "reuniao_id")
    private Reuniao reuniao;

    @OneToMany(mappedBy = "processo")
    @ToString.Exclude
    private List<Voto> votos;
}