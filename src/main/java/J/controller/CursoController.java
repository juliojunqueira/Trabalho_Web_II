package J.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;
import java.util.Optional;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import J.entity.Curso;
import J.repository.CursoRepository;

@RestController
public class CursoController {

    @Autowired
    private CursoRepository cursoRepository;

    @GetMapping("/cursos")
    public List<Curso> listarCursos() {
        return cursoRepository.findAll();
    }

    @PostMapping("/cursos")
    public Curso cadastrarCurso(@RequestBody Curso curso) {
        return cursoRepository.save(curso);
    }

    @GetMapping("/cursos/{id}")
    public Optional<Curso> buscarCursoPorId(@PathVariable Long id) {

        return cursoRepository.findById(id);
    }
 
@PutMapping("/cursos/{id}")
public Curso atualizarCurso(@PathVariable Long id,
                            @RequestBody Curso cursoAtualizado) {

    Curso curso = cursoRepository.findById(id).orElseThrow();

    curso.setNome(cursoAtualizado.getNome());
    curso.setDescricao(cursoAtualizado.getDescricao());
    curso.setAlunos(cursoAtualizado.getAlunos());

    return cursoRepository.save(curso);
}
@DeleteMapping("/cursos/{id}")
public void deletarCurso(@PathVariable Long id) {

    cursoRepository.deleteById(id);
}
}