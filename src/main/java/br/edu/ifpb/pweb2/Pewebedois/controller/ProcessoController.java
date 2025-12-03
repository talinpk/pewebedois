package br.edu.ifpb.pweb2.Pewebedois.controller;

import br.edu.ifpb.pweb2.Pewebedois.model.Aluno;
import br.edu.ifpb.pweb2.Pewebedois.model.Processo;
import br.edu.ifpb.pweb2.Pewebedois.model.Professor;
import br.edu.ifpb.pweb2.Pewebedois.repository.AlunoRepository;
import br.edu.ifpb.pweb2.Pewebedois.repository.AssuntoRepository;
import br.edu.ifpb.pweb2.Pewebedois.repository.ProcessoRepository;
import br.edu.ifpb.pweb2.Pewebedois.repository.ProfessorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Controller
@RequestMapping("/processos")
public class ProcessoController {

    @Autowired private ProcessoRepository processoRepository;
    @Autowired private AlunoRepository alunoRepository;
    @Autowired private AssuntoRepository assuntoRepository;
    @Autowired private ProfessorRepository professorRepository; // Novo!

    // Listagem geral (para Aluno ver o dele, ou Admin ver tudo)
    @GetMapping
    public String listar(Model model) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Aluno aluno = alunoRepository.findByLogin(username);

        if (aluno != null) {
            model.addAttribute("processos", processoRepository.findByInteressado(aluno));
        } else {
            // Se não é aluno, manda pra tela de coordenação ou lista tudo
            return "redirect:/processos/coordenador";
        }
        return "processo/list";
    }

    // --- ÁREA DO ALUNO ---

    @GetMapping("/novo")
    public String formulario(Model model) {
        model.addAttribute("processo", new Processo());
        model.addAttribute("assuntos", assuntoRepository.findAll());
        return "processo/form";
    }

    @PostMapping("/salvar")
    public String salvar(Processo processo) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Aluno aluno = alunoRepository.findByLogin(username);

        processo.setInteressado(aluno);
        processo.setStatus("CRIADO");
        processo.setDataRecepcao(LocalDate.now());
        processo.setNumero(String.valueOf(System.currentTimeMillis()));

        processoRepository.save(processo);
        return "redirect:/processos";
    }

    // --- ÁREA DO COORDENADOR (REQFUNC 8) ---

    @GetMapping("/coordenador")
    public String listarParaCoordenador(Model model) {
        // Lista todos os processos
        model.addAttribute("processos", processoRepository.findAll());
        // Lista todos os professores (para preencher o select de relator)
        model.addAttribute("professores", professorRepository.findAll());
        return "processo/coordenador";
    }

    @PostMapping("/distribuir")
    public String distribuir(@RequestParam("idProcesso") Long idProcesso,
                             @RequestParam("idRelator") Long idRelator) {

        Processo processo = processoRepository.findById(idProcesso).orElse(null);
        Professor relator = professorRepository.findById(idRelator).orElse(null);

        if (processo != null && relator != null) {
            processo.setRelator(relator);
            processo.setStatus("DISTRIBUIDO");
            processo.setDataDistribuicao(LocalDate.now());
            processoRepository.save(processo);
        }

        return "redirect:/processos/coordenador";
    }
}