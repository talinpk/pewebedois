package br.edu.ifpb.pweb2.Pewebedois.repository;

import br.edu.ifpb.pweb2.Pewebedois.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlunoRepository extends JpaRepository<Aluno, Long> {
    Aluno findByLogin(String login); // Usaremos no login
}