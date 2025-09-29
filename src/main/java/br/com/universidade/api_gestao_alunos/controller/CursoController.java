package br.com.universidade.api_gestao_alunos.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import br.com.universidade.api_gestao_alunos.repository.CursoRepository;
import br.com.universidade.model.Curso;

@RestController
@RequestMapping("/cursos")
public class CursoController {

    @Autowired
    private CursoRepository cursoRepository;

    @PostMapping // Mapeia para POST /cursos para cadastrar um curso [cite: 74, 75]
    public Curso criarCurso(@RequestBody Curso curso) {
        return cursoRepository.save(curso);
    }

    @GetMapping // Mapeia para GET /cursos para listar todos os cursos [cite: 76, 77]
    public List<Curso> listarCursos() {
        return cursoRepository.findAll();
    }

    @GetMapping("/{id}") // Mapeia para GET /cursos/{id} para buscar um curso por ID [cite: 78]
    public ResponseEntity<Curso> buscarCursoPorId(@PathVariable Long id) {
        return cursoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}") // Mapeia para PUT /cursos/{id} para atualizar um curso [cite: 79, 80]
    public ResponseEntity<Curso> atualizarCurso(@PathVariable Long id, @RequestBody Curso cursoDetalhes) {
        return cursoRepository.findById(id)
                .map(curso -> {
                    curso.setNome(cursoDetalhes.getNome());
                    curso.setCargaHoraria(cursoDetalhes.getCargaHoraria());
                    Curso cursoAtualizado = cursoRepository.save(curso);
                    return ResponseEntity.ok(cursoAtualizado);
                }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}") // Mapeia para DELETE /cursos/{id} para excluir um curso [cite: 81, 82]
    public ResponseEntity<Object> deletarCurso(@PathVariable Long id) {
        return cursoRepository.findById(id)
                .map(curso -> {
                    cursoRepository.delete(curso);
                    return ResponseEntity.noContent().build();
                }).orElse(ResponseEntity.notFound().build());
    }
}