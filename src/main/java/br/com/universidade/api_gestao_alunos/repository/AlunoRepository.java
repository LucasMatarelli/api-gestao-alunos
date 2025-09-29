package br.com.universidade.api_gestao_alunos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.universidade.model.Aluno;

// JpaRepository fornece os métodos CRUD prontos para a entidade Aluno
public interface AlunoRepository extends JpaRepository<Aluno, Long> {
}