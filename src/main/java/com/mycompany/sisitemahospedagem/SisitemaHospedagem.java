package com.mycompany.sisitemahospedagem;

import apoio.Entrada;
import controller.ControlaHospede;
import controller.ControlaQuarto;
import controller.ControlaReserva;
import model.Hospede;
import model.Quarto;
import model.Reserva;

public class SisitemaHospedagem {

    public static void main(String[] args) {

        ControlaHospede controlaHospede = new ControlaHospede();
        ControlaQuarto controlaQuarto = new ControlaQuarto();
        ControlaReserva controlaReserva = new ControlaReserva();
        int opcao = 0;

        while (opcao != 99) {
            opcao = Entrada.leiaInt(
                      "--- HÓSPEDES ---\n"
                    + "[1] Cadastrar Hóspede\n"
                    + "[2] Listar Hóspedes\n"
                    + "[3] Editar Hóspede\n"
                    + "[4] Excluir Hóspede\n"
                    + "--- QUARTOS ---\n"
                    + "[5] Cadastrar Quarto\n"
                    + "[6] Listar Quartos\n"
                    + "[7] Editar Quarto\n"
                    + "[8] Excluir Quarto\n"
                    + "--- RESERVAS ---\n"
                    + "[9] Cadastrar Reserva\n"
                    + "[10] Listar Reservas\n"
                    + "[11] Editar Reserva\n"
                    + "[12] Excluir Reserva\n"
                    + "[13] Adicionar Quarto a uma Reserva\n"
                    + "[99] Sair");


         
            if (opcao == 1) {
                String nome = Entrada.leiaString("Informe o nome do hóspede");
                String cpf = Entrada.leiaString("Informe o CPF");
                String telefone = Entrada.leiaString("Informe o telefone");
                String email = Entrada.leiaString("Informe o email");
                String dataNascimento = Entrada.leiaString("Informe a data de nascimento (dd/mm/aaaa)");
                Hospede h = new Hospede(nome, cpf, telefone, email, dataNascimento);
                controlaHospede.salvar(h);
                System.out.println("Hóspede cadastrado com sucesso!");

            } else if (opcao == 2) {
                controlaHospede.imprimir();

            }
            else if (opcao == 3) {
                controlaHospede.imprimir();
                Hospede h = controlaHospede.procura(Entrada.leiaInt("Informe o código do hóspede que deseja editar"));
                controlaHospede.editar(h);
                System.out.println("Hóspede editado com sucesso!");

            } else if (opcao == 4) {
                controlaHospede.imprimir();
                Hospede h = controlaHospede.procura(Entrada.leiaInt("Informe o código do hóspede que deseja excluir"));
                controlaHospede.excluir(h);
                System.out.println("Hóspede excluído com sucesso!");


                
                
                
            } else if (opcao == 5) {
                int numero = Entrada.leiaInt("Informe o número do quarto");
                String tipo = Entrada.leiaString("Informe o tipo (Simples / Duplo / Suíte)");
                double precoDiaria = Entrada.leiaDouble("Informe o preço da diária");
                int capacidade = Entrada.leiaInt("Informe a capacidade (nº de pessoas)");
                boolean disponivel = Entrada.leiaBoolean("O quarto está disponível?");
                Quarto q = new Quarto(numero, tipo, precoDiaria, capacidade, disponivel);
                controlaQuarto.salvar(q);
                System.out.println("Quarto cadastrado com sucesso!");

            } else if (opcao == 6) {
                controlaQuarto.imprimir();

            } else if (opcao == 7) {
                controlaQuarto.imprimir();
                Quarto q = controlaQuarto.procura(Entrada.leiaInt("Informe o código do quarto que deseja editar"));
                controlaQuarto.editar(q);
                System.out.println("Quarto editado com sucesso!");

            } else if (opcao == 8) {
                controlaQuarto.imprimir();
                Quarto q = controlaQuarto.procura(Entrada.leiaInt("Informe o código do quarto que deseja excluir"));
                controlaQuarto.excluir(q);
                System.out.println("Quarto excluído com sucesso!");

                
                
                
            } else if (opcao == 9) {
                controlaHospede.imprimir();
                Hospede h = controlaHospede.procura(Entrada.leiaInt("Informe o código do hóspede para a reserva"));
                String dataEntrada = Entrada.leiaString("Informe a data de entrada (dd/mm/aaaa)");
                String dataSaida = Entrada.leiaString("Informe a data de saída (dd/mm/aaaa)");
                double valorTotal = Entrada.leiaDouble("Informe o valor total da reserva");
                Reserva r = new Reserva(dataEntrada, dataSaida, valorTotal, h);
                controlaReserva.salvar(r);
                System.out.println("Reserva cadastrada com sucesso! Código: " + r.getCodigo());

            } else if (opcao == 10) {
                controlaReserva.imprimir();

            } else if (opcao == 11) {
                controlaReserva.imprimir();
                Reserva r = controlaReserva.procura(Entrada.leiaInt("Informe o código da reserva que deseja editar"));
                controlaReserva.editar(r);
                System.out.println("Reserva editada com sucesso!");

            } else if (opcao == 12) {
                controlaReserva.imprimir();
                Reserva r = controlaReserva.procura(Entrada.leiaInt("Informe o código da reserva que deseja excluir"));
                controlaReserva.excluir(r);
                System.out.println("Reserva excluída com sucesso!");

            } else if (opcao == 13) {
                controlaReserva.imprimir();
                Reserva r = controlaReserva.procura(Entrada.leiaInt("Informe o código da reserva"));
                controlaQuarto.imprimir();
                char continuar = 'c';
                while (continuar == 'c') {
                    Quarto q = controlaQuarto.procura(Entrada.leiaInt("Informe o código do quarto a adicionar"));
                    r.adicionarQuarto(q);
                    System.out.println("Quarto adicionado à reserva com sucesso!");
                    continuar = Entrada.leiaChar("Deseja adicionar mais um quarto? [c para continuar / qualquer tecla para sair]");
                }
            }
        }

        System.exit(0);
    }
}