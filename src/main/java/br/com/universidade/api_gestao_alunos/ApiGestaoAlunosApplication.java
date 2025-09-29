package br.com.universidade.api_gestao_alunos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
// Adiciona EntityScan para incluir o pacote 'model' (onde as entidades estão)
@EntityScan(basePackages = {"br.com.universidade.model"}) 
public class ApiGestaoAlunosApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApiGestaoAlunosApplication.class, args);
    }
}