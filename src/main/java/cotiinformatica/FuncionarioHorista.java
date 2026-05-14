package cotiinformatica;

public class FuncionarioHorista extends Funcionario {
    //Atributos:
    public Double valorHora;
    public Integer quantidadeHoras;

    //Método:
    public Double calcularPagamento() {
        return valorHora * quantidadeHoras;
    }
}




