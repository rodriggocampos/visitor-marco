package org.example;

public class PessoaVisitorXML implements Visitor {

    @Override
    public String exibirAluno(Aluno aluno) {
        return "<Aluno>\n" +
                "  <matricula>" + aluno.getMatricula() + "</matricula>\n" +
                "  <nome>" + aluno.getNome() + "</nome>\n" +
                "  <curso>" + aluno.getNomeCurso() + "</curso>\n" +
                "</Aluno>";
    }

    @Override
    public String exibirProfessor(Professor professor) {
        return "<Professor>\n" +
                "  <matricula>" + professor.getMatricula() + "</matricula>\n" +
                "  <nome>" + professor.getNome() + "</nome>\n" +
                "  <titulacao>" + professor.getTitulacao() + "</titulacao>\n" +
                "</Professor>";
    }

    @Override
    public String exibirFuncionario(Funcionario funcionario) {
        return "<Funcionario>\n" +
                "  <codigo>" + funcionario.getCodigo() + "</codigo>\n" +
                "  <nome>" + funcionario.getNome() + "</nome>\n" +
                "  <salario>" + funcionario.getSalario() + "</salario>\n" +
                "</Funcionario>";
    }
}

