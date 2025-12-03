package br.edu.ifpb.pweb2.Pewebedois.repository;

import br.edu.ifpb.pweb2.Pewebedois.model.Aluno;
import br.edu.ifpb.pweb2.Pewebedois.model.Processo;
import br.edu.ifpb.pweb2.Pewebedois.model.Professor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProcessoRepository extends JpaRepository<Processo, Long> {

    // REQFUNC 2: Aluno vê seus processos
    List<Processo> findByInteressado(Aluno interessado);

    // REQFUNC 3: Professor vê processos dele
    List<Processo> findByRelator(Professor relator);

    // REQFUNC 7: Filtros do Coordenador (Query customizada complexa)
    @Query("SELECT p FROM Processo p WHERE " +
            "(:status IS NULL OR p.status = :status) AND " +
            "(:alunoId IS NULL OR p.interessado.id = :alunoId) AND " +
            "(:relatorId IS NULL OR p.relator.id = :relatorId)")
    List<Processo> findByFiltros(String status, Long alunoId, Long relatorId);
}