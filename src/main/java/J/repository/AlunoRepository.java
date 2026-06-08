package J.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import J.entity.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {

}