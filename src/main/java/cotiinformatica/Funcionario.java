package cotiinformatica;

import java.time.LocalDate;
import java.util.UUID;

public class Funcionario {

    public UUID id;
    public String nome;
    public String cpf;
    public String matricula;
    public LocalDate dataAdmissao;

    //Método construtor
    public Funcionario() {
        id = UUID.randomUUID();
    }


}
