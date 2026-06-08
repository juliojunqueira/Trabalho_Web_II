package J.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import J.entity.Aluno;
import J.repository.AlunoRepository;

@RestController
public class AlunoController {

    @Autowired
    private AlunoRepository alunoRepository;

    @GetMapping("/alunos")
    public List<Aluno> listarAlunos() {
        return alunoRepository.findAll();
    }

    @PostMapping("/alunos")
    public Aluno cadastrarAluno(@RequestBody Aluno aluno) {
        return alunoRepository.save(aluno);
    }

    @GetMapping("/alunos/{id}")
    public Optional<Aluno> buscarAlunoPorId(@PathVariable Long id) {
        return alunoRepository.findById(id);
    }

    @PutMapping("/alunos/{id}")
    public Aluno atualizarAluno(@PathVariable Long id,
                                @RequestBody Aluno alunoAtualizado) {

        Aluno aluno = alunoRepository.findById(id).orElseThrow();

        aluno.setNome(alunoAtualizado.getNome());

        return alunoRepository.save(aluno);
    }

    @DeleteMapping("/alunos/{id}")
    public void deletarAluno(@PathVariable Long id) {
        alunoRepository.deleteById(id);
    }
}