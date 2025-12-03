package br.edu.ifpb.pweb2.Pewebedois.service;

import br.edu.ifpb.pweb2.Pewebedois.model.Aluno;
import br.edu.ifpb.pweb2.Pewebedois.model.Professor;
import br.edu.ifpb.pweb2.Pewebedois.repository.AlunoRepository;
import br.edu.ifpb.pweb2.Pewebedois.repository.ProfessorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class PewebedoisUserDetailsService implements UserDetailsService {

    @Autowired
    private AlunoRepository alunoRepository;

    @Autowired
    private ProfessorRepository professorRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 1. Tenta achar como Aluno
        Aluno aluno = alunoRepository.findByLogin(username);
        if (aluno != null) {
            return User.builder()
                    .username(aluno.getLogin())
                    .password(aluno.getSenha())
                    .roles("ALUNO")
                    .build();
        }

        // 2. Se não achou, tenta como Professor
        Professor prof = professorRepository.findByLogin(username);
        if (prof != null) {
            String role = prof.isCoordenador() ? "COORDENADOR" : "PROFESSOR";
            return User.builder()
                    .username(prof.getLogin())
                    .password(prof.getSenha())
                    .roles(role)
                    .build();
        }

        throw new UsernameNotFoundException("Usuário não encontrado: " + username);
    }
}