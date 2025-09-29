package br.com.universidade.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import lombok.Data; // Adiciona a anotação para gerar Getters e Setters
import lombok.NoArgsConstructor; // É bom ter o construtor vazio para a JPA

@Entity 
@Data // Gera Getters, Setters, toString(), equals() e hashCode()
@NoArgsConstructor // Gera um construtor sem argumentos para a JPA
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String email;
    private String dataNascimento; // Se for String (verifique se não é LocalDate)

    // Relação com Curso
    @ManyToOne
    @JoinColumn(name = "curso_id")
    private Curso curso;
}