package J.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import J.entity.Curso;

public interface CursoRepository extends JpaRepository<Curso, Long> {

}