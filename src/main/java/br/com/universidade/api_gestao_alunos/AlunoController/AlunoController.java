package br.com.universidade.api_gestao_alunos.AlunoController;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import br.com.universidade.api_gestao_alunos.repository.AlunoRepository;
import br.com.universidade.model.Aluno;

@RestController
@RequestMapping("/alunos")
public class AlunoController {

    @Autowired
    private AlunoRepository alunoRepository;

    @PostMapping // Mapeia para POST /alunos para cadastrar um aluno vinculado a um curso [cite: 84, 85]
    public Aluno criarAluno(@RequestBody Aluno aluno) {
        return alunoRepository.save(aluno);
    }

    @GetMapping // Mapeia para GET /alunos para listar todos os alunos [cite: 86]
    public List<Aluno> listarAlunos() {
        return alunoRepository.findAll();
    }

    @GetMapping("/{id}") // Mapeia para GET /alunos/{id} para buscar um aluno por ID [cite: 87, 88]
    public ResponseEntity<Aluno> buscarAlunoPorId(@PathVariable Long id) {
        return alunoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}") // Mapeia para PUT /alunos/{id} para atualizar dados do aluno [cite: 89, 90]
    public ResponseEntity<Aluno> atualizarAluno(@PathVariable Long id, @RequestBody Aluno alunoDetalhes) {
        return alunoRepository.findById(id)
                .map(aluno -> {
                    aluno.setNome(alunoDetalhes.getNome());
                    aluno.setEmail(alunoDetalhes.getEmail());
                    aluno.setDataNascimento(alunoDetalhes.getDataNascimento());
                    aluno.setCurso(alunoDetalhes.getCurso());
                    Aluno alunoAtualizado = alunoRepository.save(aluno);
                    return ResponseEntity.ok(alunoAtualizado);
                }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}") // Mapeia para DELETE /alunos/{id} para excluir um aluno [cite: 91, 92]
    public ResponseEntity<Object> deletarAluno(@PathVariable Long id) {
        return alunoRepository.findById(id)
                .map(aluno -> {
                    alunoRepository.delete(aluno);
                    return ResponseEntity.noContent().build();
                }).orElse(ResponseEntity.notFound().build());
    }
}