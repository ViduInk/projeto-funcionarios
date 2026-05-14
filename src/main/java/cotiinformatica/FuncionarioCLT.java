package cotiinformatica;

public class FuncionarioCLT extends Funcionario {
    //Atributos:
    public Double salarioBase;
    public Double valorBeneficios;
    public Double valorDescontos;

    //Métodos:
    public Double calcularSalarioBruto() {
        return salarioBase + valorBeneficios;
    }

    public Double calcularSalarioLiquido() {
        return calcularSalarioBruto() - valorDescontos;

    }


}
