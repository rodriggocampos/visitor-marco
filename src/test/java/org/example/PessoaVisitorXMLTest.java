package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class PessoaVisitorXMLTest {
    @Test
    void deveExibirAlunoXML() {
        Aluno aluno = new Aluno(1, "Ana", new Curso("Sistemas de Informação"));

        PessoaVisitorXML visitor = new PessoaVisitorXML();
        String esperado = "<Aluno>\n" +
                "  <matricula>1</matricula>\n" +
                "  <nome>Ana</nome>\n" +
                "  <curso>Sistemas de Informação</curso>\n" +
                "</Aluno>";
        assertEquals(esperado, visitor.exibirAluno(aluno));
    }

    @Test
    void deveExibirProfessorXML() {
        Professor professor = new Professor(1, "Maria", "Doutorado");

        PessoaVisitorXML visitor = new PessoaVisitorXML();
        String esperado = "<Professor>\n" +
                "  <matricula>1</matricula>\n" +
                "  <nome>Maria</nome>\n" +
                "  <titulacao>Doutorado</titulacao>\n" +
                "</Professor>";
        assertEquals(esperado, visitor.exibirProfessor(professor));
    }

    @Test
    void deveExibirFuncionarioXML() {
        Funcionario funcionario = new Funcionario(1, "Pedro", 5000.0f);

        PessoaVisitorXML visitor = new PessoaVisitorXML();
        String esperado = "<Funcionario>\n" +
                "  <codigo>1</codigo>\n" +
                "  <nome>Pedro</nome>\n" +
                "  <salario>5000.0</salario>\n" +
                "</Funcionario>";
        assertEquals(esperado, visitor.exibirFuncionario(funcionario));
    }

}