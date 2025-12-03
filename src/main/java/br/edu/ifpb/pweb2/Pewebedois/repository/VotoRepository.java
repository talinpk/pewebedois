package br.edu.ifpb.pweb2.Pewebedois.repository;

import br.edu.ifpb.pweb2.Pewebedois.model.Processo;
import br.edu.ifpb.pweb2.Pewebedois.model.Voto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface VotoRepository extends JpaRepository<Voto, Long> {
    List<Voto> findByProcesso(Processo processo);
}