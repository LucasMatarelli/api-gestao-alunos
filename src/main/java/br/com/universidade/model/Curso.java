package br.com.universidade.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data // Anotação do Lombok para gerar getters, setters, toString, etc. 
@Entity // Anotação do JPA que indica que esta classe é uma entidade do banco de dados
public class Curso {

    @Id // Marca o campo como a chave primária da tabela [cite: 13]
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Define que o ID será gerado automaticamente pelo banco
    private Long id;

    private String nome; // [cite: 14]
    private Integer cargaHoraria; // [cite: 15]
}