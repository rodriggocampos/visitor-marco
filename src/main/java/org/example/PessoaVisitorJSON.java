package org.example;
public class PessoaVisitorJSON implements Visitor {

    @Override
    public String exibirAluno(Aluno aluno) {
        return "{\n" +
                "  \"tipo\": \"Aluno\",\n" +
                "  \"matricula\": " + aluno.getMatricula() + ",\n" +
                "  \"nome\": \"" + aluno.getNome() + "\",\n" +
                "  \"curso\": \"" + aluno.getNomeCurso() + "\"\n" +
                "}";
    }

    @Override
    public String exibirProfessor(Professor professor) {
        return "{\n" +
                "  \"tipo\": \"Professor\",\n" +
                "  \"matricula\": " + professor.getMatricula() + ",\n" +
                "  \"nome\": \"" + professor.getNome() + "\",\n" +
                "  \"titulacao\": \"" + professor.getTitulacao() + "\"\n" +
                "}";
    }

    @Override
    public String exibirFuncionario(Funcionario funcionario) {
        return "{\n" +
                "  \"tipo\": \"Funcionario\",\n" +
                "  \"codigo\": " + funcionario.getCodigo() + ",\n" +
                "  \"nome\": \"" + funcionario.getNome() + "\",\n" +
                "  \"salario\": " + funcionario.getSalario() + "\n" +
                "}";
    }
}

