package br.edu.ifpb.pweb2.Pewebedois.config;

import br.edu.ifpb.pweb2.Pewebedois.model.Aluno;
import br.edu.ifpb.pweb2.Pewebedois.model.Assunto;
import br.edu.ifpb.pweb2.Pewebedois.model.Processo;
import br.edu.ifpb.pweb2.Pewebedois.model.Professor;
import br.edu.ifpb.pweb2.Pewebedois.repository.AlunoRepository;
import br.edu.ifpb.pweb2.Pewebedois.repository.AssuntoRepository;
import br.edu.ifpb.pweb2.Pewebedois.repository.ProcessoRepository;
import br.edu.ifpb.pweb2.Pewebedois.repository.ProfessorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.time.LocalDate;

@Configuration
public class CarregadorDeDados {

    @Bean
    public CommandLineRunner carregarDados(ProfessorRepository professorRepository,
                                           AlunoRepository alunoRepository,
                                           AssuntoRepository assuntoRepository,
                                           ProcessoRepository processoRepository,
                                           PasswordEncoder passwordEncoder) {
        return args -> {
            // 1. Cria Admin (Se não existir)
            Professor admin = null;
            if (professorRepository.count() == 0) {
                admin = new Professor();
                admin.setNome("Administrador (Coordenador)");
                admin.setLogin("admin");
                admin.setMatricula("111111");
                admin.setSenha(passwordEncoder.encode("admin"));
                admin.setCoordenador(true);
                professorRepository.save(admin);
            } else {
                admin = professorRepository.findByLogin("admin");
            }

            // 2. Cria Aluno (Se não existir)
            Aluno aluno = null;
            if (alunoRepository.count() == 0) {
                aluno = new Aluno();
                aluno.setNome("João Aluno");
                aluno.setLogin("aluno");
                aluno.setMatricula("20201234");
                aluno.setSenha(passwordEncoder.encode("aluno"));
                alunoRepository.save(aluno);
            } else {
                aluno = alunoRepository.findByLogin("aluno");
            }

            // 3. Cria Assuntos
            Assunto a1 = null, a2 = null;
            if (assuntoRepository.count() == 0) {
                a1 = criarAssunto(assuntoRepository, "Dispensa de Disciplina");
                a2 = criarAssunto(assuntoRepository, "Abono de Faltas");
                criarAssunto(assuntoRepository, "Revisão de Nota");
            } else {
                a1 = assuntoRepository.findAll().get(0);
                a2 = assuntoRepository.findAll().get(1);
            }

            // 4. CRIA PROCESSOS PRONTOS (O que o professor pediu!)
            if (processoRepository.count() == 0) {
                // Processo 1: Novo (Status CRIADO) - Para o Coordenador distribuir
                Processo p1 = new Processo();
                p1.setNumero("2025001");
                p1.setInteressado(aluno);
                p1.setAssunto(a1);
                p1.setTextoRequerimento("Solicito dispensa de PWEB1.");
                p1.setDataRecepcao(LocalDate.now());
                p1.setStatus("CRIADO");
                processoRepository.save(p1);

                // Processo 2: Já Distribuído (Status DISTRIBUIDO) - Para o Professor ver
                Processo p2 = new Processo();
                p2.setNumero("2025002");
                p2.setInteressado(aluno);
                p2.setAssunto(a2);
                p2.setTextoRequerimento("Fiquei doente no dia da prova.");
                p2.setDataRecepcao(LocalDate.now().minusDays(2));
                p2.setDataDistribuicao(LocalDate.now());
                p2.setStatus("DISTRIBUIDO");
                p2.setRelator(admin); // O Admin já é o relator deste
                processoRepository.save(p2);

                System.out.println("--- BANCO DE DADOS POPULADO COM SUCESSO ---");
            }
        };
    }

    private Assunto criarAssunto(AssuntoRepository repo, String nome) {
        Assunto a = new Assunto();
        a.setNome(nome);
        return repo.save(a);
    }
}