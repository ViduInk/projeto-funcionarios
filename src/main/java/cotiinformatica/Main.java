package cotiinformatica;

import javax.swing.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Main {
    static void main() {

        /*
        var funcionario = new FuncionarioCLT();

        var formatter = DateTimeFormatter.ofPattern("d/MM/yyyy");

        funcionario.nome = JOptionPane.showInputDialog("Nome do funcionário:");
        funcionario.cpf = JOptionPane.showInputDialog("CPF:");
        funcionario.matricula = JOptionPane.showInputDialog("Matricula:");
        funcionario.dataAdmissao = LocalDate.parse(JOptionPane.showInputDialog("Data de admissão:"), formatter);
        funcionario.salarioBase = Double.parseDouble(JOptionPane.showInputDialog("Salário base:"));
        funcionario.valorBeneficios = Double.parseDouble(JOptionPane.showInputDialog("Valor dos benefícios:"));
        funcionario.valorDescontos = Double.parseDouble(JOptionPane.showInputDialog("Valor dos descontos:"));

        //Calcular o valor do salário bruto deste funcionário
        var salarioBruto = funcionario.calcularSalarioBruto();
        //Calcular valor salário líquido do funcionário
        var salarioLiquido = funcionario.calcularSalarioLiquido();

        //Imprimir os dados do funcionário
        System.out.println("Dados do funcionário CLT:");
        System.out.println("ID .....................: " + funcionario.id);
        System.out.println("NOME ...................: " + funcionario.nome);
        System.out.println("CPF ....................: " + funcionario.cpf);
        System.out.println("MATRICULA ..............: " + funcionario.matricula);
        System.out.println("ADMISSÃO ...............: " + funcionario.dataAdmissao);
        System.out.println("SALÁRIO BASE ...........: " + funcionario.salarioBase);
        System.out.println("BENEFÍCIOS .............: " + funcionario.valorBeneficios);
        System.out.println("SALÁRIO BRUTO ..........: " + salarioBruto);
        System.out.println("DESCONTOS ..............: " + funcionario.valorDescontos);
        System.out.println("TOTAL LÍQUIDO ..........: " + salarioLiquido);
        */

        var funcionario = new FuncionarioHorista();

        var formatter = DateTimeFormatter.ofPattern("d/MM/yyyy");

        funcionario.nome = JOptionPane.showInputDialog("Nome do funcionário:");
        funcionario.cpf = JOptionPane.showInputDialog("CPF:");
        funcionario.matricula = JOptionPane.showInputDialog("Matricula:");
        funcionario.dataAdmissao = LocalDate.parse(JOptionPane.showInputDialog("Data de admissão:"), formatter);
        funcionario.valorHora = Double.parseDouble(JOptionPane.showInputDialog("Valor por hora:"));
        funcionario.quantidadeHoras = Integer.parseInt(JOptionPane.showInputDialog("Quantidade de horas:"));

        //Calcular o salário final deste funcionário
        var salarioHora = funcionario.calcularPagamento();

        //Imprimir os dados do funcionário
        System.out.println("Dados do funcionário Horista:");
        System.out.println("ID .....................: " + funcionario.id);
        System.out.println("NOME ...................: " + funcionario.nome);
        System.out.println("CPF ....................: " + funcionario.cpf);
        System.out.println("MATRICULA ..............: " + funcionario.matricula);
        System.out.println("ADMISSÃO ...............: " + funcionario.dataAdmissao);
        System.out.println("VALOR POR HORA .........: " + funcionario.valorHora);
        System.out.println("QUANTIDADE DE HORAS ....: " + funcionario.quantidadeHoras);
        System.out.println("TOTAL ..................: " + salarioHora);
    }
}