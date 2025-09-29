package br.com.universidade.api_gestao_alunos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.universidade.model.Curso;

// A interface estende JpaRepository, passando a entidade (Curso) e o tipo da chave primária (Long)
// Com isso, ganhamos todos os métodos CRUD básicos sem precisar escrever nenhuma implementação.
public interface CursoRepository extends JpaRepository<Curso, Long> {
}