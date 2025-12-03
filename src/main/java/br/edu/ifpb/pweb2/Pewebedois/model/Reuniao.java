package br.edu.ifpb.pweb2.Pewebedois.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;
import java.time.LocalDate;
import java.util.List;

@Data
@Entity
public class Reuniao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dataReuniao;

    @Enumerated(EnumType.STRING)
    private StatusReuniao status = StatusReuniao.PROGRAMADA;

    @Lob
    private byte[] ata;

    @ManyToOne
    @JoinColumn(name = "colegiado_id")
    private Colegiado colegiado;

    @OneToMany(mappedBy = "reuniao")
    @ToString.Exclude
    private List<Processo> processosEmPauta;
}