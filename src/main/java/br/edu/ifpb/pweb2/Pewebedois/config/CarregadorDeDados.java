package br.edu.ifpb.pweb2.Pewebedois.config;

import br.edu.ifpb.pweb2.Pewebedois.model.Aluno;
import br.edu.ifpb.pweb2.Pewebedois.model.Assunto;
import br.edu.ifpb.pweb2.Pewebedois.model.Professor;
import br.edu.ifpb.pweb2.Pewebedois.repository.AlunoRepository;
import br.edu.ifpb.pweb2.Pewebedois.repository.AssuntoRepository;
import br.edu.ifpb.pweb2.Pewebedois.repository.ProfessorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class CarregadorDeDados {

    @Bean
    public CommandLineRunner carregarDados(ProfessorRepository professorRepository,
                                           AlunoRepository alunoRepository,
                                           AssuntoRepository assuntoRepository, // Adicionei este repositório
                                           PasswordEncoder passwordEncoder) {
        return args -> {
            // 1. Cria Admin
            if (professorRepository.count() == 0) {
                Professor admin = new Professor();
                admin.setNome("Administrador");
                admin.setLogin("admin");
                admin.setMatricula("111111");
                admin.setSenha(passwordEncoder.encode("admin"));
                admin.setCoordenador(true);
                professorRepository.save(admin);
            }

            // 2. Cria Aluno
            if (alunoRepository.count() == 0) {
                Aluno aluno = new Aluno();
                aluno.setNome("João Aluno");
                aluno.setLogin("aluno");
                aluno.setMatricula("20201234");
                aluno.setSenha(passwordEncoder.encode("aluno"));
                alunoRepository.save(aluno);
            }

            // 3. Cria Assuntos (Novo!)
            if (assuntoRepository.count() == 0) {
                criarAssunto(assuntoRepository, "Dispensa de Disciplina");
                criarAssunto(assuntoRepository, "Abono de Faltas");
                criarAssunto(assuntoRepository, "Revisão de Nota");
            }
        };
    }

    private void criarAssunto(AssuntoRepository repo, String nome) {
        Assunto a = new Assunto();
        a.setNome(nome);
        repo.save(a);
    }
}