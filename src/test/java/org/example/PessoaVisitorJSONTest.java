package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class PessoaVisitorJSONTest {
    @Test
    void deveExibirAlunoJSON() {
        Aluno aluno = new Aluno(1, "Ana", new Curso("Sistemas de Informação"));

        PessoaVisitorJSON visitor = new PessoaVisitorJSON();
        String esperado = "{\n" +
                "  \"tipo\": \"Aluno\",\n" +
                "  \"matricula\": 1,\n" +
                "  \"nome\": \"Ana\",\n" +
                "  \"curso\": \"Sistemas de Informação\"\n" +
                "}";
        assertEquals(esperado, visitor.exibirAluno(aluno));
    }

    @Test
    void deveExibirProfessorJSON() {
        Professor professor = new Professor(1, "Maria", "Doutorado");

        PessoaVisitorJSON visitor = new PessoaVisitorJSON();
        String esperado = "{\n" +
                "  \"tipo\": \"Professor\",\n" +
                "  \"matricula\": 1,\n" +
                "  \"nome\": \"Maria\",\n" +
                "  \"titulacao\": \"Doutorado\"\n" +
                "}";
        assertEquals(esperado, visitor.exibirProfessor(professor));
    }

    @Test
    void deveExibirFuncionarioJSON() {
        Funcionario funcionario = new Funcionario(1, "Pedro", 5000.0f);

        PessoaVisitorJSON visitor = new PessoaVisitorJSON();
        String esperado = "{\n" +
                "  \"tipo\": \"Funcionario\",\n" +
                "  \"codigo\": 1,\n" +
                "  \"nome\": \"Pedro\",\n" +
                "  \"salario\": 5000.0\n" +
                "}";
        assertEquals(esperado, visitor.exibirFuncionario(funcionario));
    }

}