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

        int opcao = 0;
        ControlaHospede controlaHospede = new ControlaHospede();
        ControlaQuarto controlaQuarto = new ControlaQuarto();
        ControlaReserva controlaReserva = new ControlaReserva();

        while (opcao != 99) {
            opcao = Entrada.leiaInt("SISTEMA DE HOSPEDAGEM\n"
                    + "--- HÓSPEDES ---\n"
                    + "[1] Cadastrar Hóspede\n"
                    + "[2] Listar Hóspedes\n"
                    + "[3] Consultar Hóspede\n"
                    + "[4] Editar Hóspede\n"
                    + "[5] Excluir Hóspede\n"
                    + "--- QUARTOS ---\n"
                    + "[6] Cadastrar Quarto\n"
                    + "[7] Listar Quartos\n"
                    + "[8] Consultar Quarto\n"
                    + "[9] Editar Quarto\n"
                    + "[10] Excluir Quarto\n"
                    + "--- RESERVAS ---\n"
                    + "[11] Cadastrar Reserva\n"
                    + "[12] Listar Reservas\n"
                    + "[13] Consultar Reserva\n"
                    + "[14] Editar Reserva\n"
                    + "[15] Excluir Reserva\n"
                    + "[16] Adicionar Quarto a uma Reserva\n"
                    + "[99] Sair do sistema");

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
                System.out.println("=== LISTA DE HÓSPEDES ===");
                controlaHospede.imprimir();

            } else if (opcao == 3) {
                int codigo = Entrada.leiaInt("Informe o código do hóspede");
                Hospede temp = controlaHospede.procura(codigo);
                if (temp != null) {
                    temp.imprimeAtributos();
                } else {
                    System.out.println("Hóspede não encontrado.");
                }

            } else if (opcao == 4) {
                controlaHospede.imprimir();
                int codigo = Entrada.leiaInt("Informe o código do hóspede que deseja editar");
                String nome = Entrada.leiaString("Novo nome");
                String cpf = Entrada.leiaString("Novo CPF");
                String telefone = Entrada.leiaString("Novo telefone");
                String email = Entrada.leiaString("Novo email");
                String dataNascimento = Entrada.leiaString("Nova data de nascimento");
                controlaHospede.editar(codigo, nome, cpf, telefone, email, dataNascimento);
                System.out.println("Hóspede editado com sucesso!");

            } else if (opcao == 5) {
                controlaHospede.imprimir();
                int codigo = Entrada.leiaInt("Informe o código do hóspede que deseja excluir");
                controlaHospede.excluir(codigo);
                System.out.println("Hóspede excluído com sucesso!");

            } else if (opcao == 6) {
                int numero = Entrada.leiaInt("Informe o número do quarto");
                String tipo = Entrada.leiaString("Informe o tipo (Simples / Duplo / Suíte)");
                double precoDiaria = Entrada.leiaDouble("Informe o preço da diária");
                int capacidade = Entrada.leiaInt("Informe a capacidade (nº de pessoas)");
                boolean disponivel = Entrada.leiaBoolean("O quarto está disponível?");
                Quarto q = new Quarto(numero, tipo, precoDiaria, capacidade, disponivel);
                controlaQuarto.salvar(q);
                System.out.println("Quarto cadastrado com sucesso!");

            } else if (opcao == 7) {
                System.out.println("=== LISTA DE QUARTOS ===");
                controlaQuarto.imprimir();

            } else if (opcao == 8) {
                int codigo = Entrada.leiaInt("Informe o código do quarto");
                Quarto temp = controlaQuarto.procura(codigo);
                if (temp != null) {
                    temp.imprimeAtributos();
                } else {
                    System.out.println("Quarto não encontrado.");
                }

            } else if (opcao == 9) {
                controlaQuarto.imprimir();
                int codigo = Entrada.leiaInt("Informe o código do quarto que deseja editar");
                String tipo = Entrada.leiaString("Novo tipo (Simples / Duplo / Suíte)");
                double precoDiaria = Entrada.leiaDouble("Novo preço da diária");
                int capacidade = Entrada.leiaInt("Nova capacidade");
                boolean disponivel = Entrada.leiaBoolean("O quarto está disponível?");
                controlaQuarto.editar(codigo, tipo, precoDiaria, capacidade, disponivel);
                System.out.println("Quarto editado com sucesso!");

            } else if (opcao == 10) {
                controlaQuarto.imprimir();
                int codigo = Entrada.leiaInt("Informe o código do quarto que deseja excluir");
                controlaQuarto.excluir(codigo);
                System.out.println("Quarto excluído com sucesso!");

            } else if (opcao == 11) {
                controlaHospede.imprimir();
                int codigoHospede = Entrada.leiaInt("Informe o código do hóspede para a reserva");
                Hospede hospede = controlaHospede.procura(codigoHospede);
                if (hospede == null) {
                    System.out.println("Hóspede não encontrado. Cadastre um hóspede primeiro.");
                } else {
                    String dataEntrada = Entrada.leiaString("Informe a data de entrada (dd/mm/aaaa)");
                    String dataSaida = Entrada.leiaString("Informe a data de saída (dd/mm/aaaa)");
                    double valorTotal = Entrada.leiaDouble("Informe o valor total da reserva");
                    Reserva r = new Reserva(dataEntrada, dataSaida, valorTotal, hospede);
                    controlaReserva.salvar(r);
                    System.out.println("Reserva cadastrada! Código: " + r.getCodigo());
                }

            } else if (opcao == 12) {
                System.out.println("=== LISTA DE RESERVAS ===");
                controlaReserva.imprimir();

            } else if (opcao == 13) {
                int codigo = Entrada.leiaInt("Informe o código da reserva");
                Reserva temp = controlaReserva.procura(codigo);
                if (temp != null) {
                    temp.imprimeAtributos();
                } else {
                    System.out.println("Reserva não encontrada.");
                }

            } else if (opcao == 14) {
                controlaReserva.imprimir();
                int codigo = Entrada.leiaInt("Informe o código da reserva que deseja editar");
                String dataEntrada = Entrada.leiaString("Nova data de entrada");
                String dataSaida = Entrada.leiaString("Nova data de saída");
                double valorTotal = Entrada.leiaDouble("Novo valor total");
                controlaReserva.editar(codigo, dataEntrada, dataSaida, valorTotal);
                System.out.println("Reserva editada com sucesso!");

            } else if (opcao == 15) {
                controlaReserva.imprimir();
                int codigo = Entrada.leiaInt("Informe o código da reserva que deseja excluir");
                controlaReserva.excluir(codigo);
                System.out.println("Reserva excluída com sucesso!");

            } else if (opcao == 16) {
                controlaReserva.imprimir();
                int codigoReserva = Entrada.leiaInt("Informe o código da reserva");
                Reserva reserva = controlaReserva.procura(codigoReserva);
                if (reserva == null) {
                    System.out.println("Reserva não encontrada.");
                } else {
                    controlaQuarto.imprimir();
                    int codigoQuarto = Entrada.leiaInt("Informe o código do quarto a adicionar");
                    Quarto quarto = controlaQuarto.procura(codigoQuarto);
                    if (quarto == null) {
                        System.out.println("Quarto não encontrado.");
                    } else {
                        reserva.adicionarQuarto(quarto);
                        System.out.println("Quarto adicionado à reserva com sucesso!");
                    }
                }
            }
        }

        System.exit(0);
    }
}
