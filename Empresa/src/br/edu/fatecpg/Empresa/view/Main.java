package br.edu.fatecpg.Empresa.view;

import br.edu.fatecpg.Empresa.model.Empresa;

public class Main {
    public static void main(String[] args) {

        Empresa empresa = new Empresa("Future Tecnologia");

      
        empresa.adicionarFuncionario("Mariana", "Desenvolvedora", 5500.00);
        empresa.adicionarFuncionario("Miguel", "Gerente", 8000.00);
        empresa.adicionarFuncionario("Nayara", "Atendente", 4800.00);

     
        empresa.adicionarCliente("Pedro Santos", "pedro@email.com");
        empresa.adicionarCliente("Luiza Costa", "luiza@email.com");
        empresa.exibirFuncionarios();
        empresa.exibirClientes();
        empresa.calcularFolhaSalarial();
    }
}