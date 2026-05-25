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

            } else if (opcao == 3) {
                Hospede h = controlaHospede.procura(Entrada.leiaInt("Informe o código do hóspede"));
                if (h != null) {
                    h.imprimeAtributos();
                } else {
                    System.out.println("Hóspede não encontrado.");
                }

            } else if (opcao == 4) {
                controlaHospede.imprimir();
                int codigo = Entrada.leiaInt("Informe o código do hóspede que deseja editar");
                Hospede h = controlaHospede.procura(codigo);
                if (h != null) {
                    controlaHospede.editar(h);
                    System.out.println("Hóspede editado com sucesso!");
                } else {
                    System.out.println("Hóspede não encontrado.");
                }

            } else if (opcao == 5) {
                controlaHospede.imprimir();
                int codigo = Entrada.leiaInt("Informe o código do hóspede que deseja excluir");
                Hospede h = controlaHospede.procura(codigo);
                if (h != null) {
                    controlaHospede.excluir(h);
                    System.out.println("Hóspede excluído com sucesso!");
                } else {
                    System.out.println("Hóspede não encontrado.");
                }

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
                controlaQuarto.imprimir();

            }
            
            else if (opcao == 8) {
                Quarto q = controlaQuarto.procura(Entrada.leiaInt("Informe o código do quarto"));
                if (q != null) {
                    q.imprimeAtributos();
                } 
                else {
                    System.out.println("Quarto não encontrado.");
                }

            }
            
            else if (opcao == 9) {
                controlaQuarto.imprimir();
                int codigo = Entrada.leiaInt("Informe o código do quarto que deseja editar");
                Quarto q = controlaQuarto.procura(codigo);
                if (q != null) {
                    controlaQuarto.editar(q);
                    System.out.println("Quarto editado com sucesso!");
                } else {
                    System.out.println("Quarto não encontrado.");
                }

            }
            
            else if (opcao == 10) {
                controlaQuarto.imprimir();
                int codigo = Entrada.leiaInt("Informe o código do quarto que deseja excluir");
                Quarto q = controlaQuarto.procura(codigo);
                if (q != null) {
                    controlaQuarto.excluir(q);
                    System.out.println("Quarto excluído com sucesso!");
                } else {
                    System.out.println("Quarto não encontrado.");
                }

            }
            
            else if (opcao == 11) {
                controlaHospede.imprimir();
                int codigoHospede = Entrada.leiaInt("Informe o código do hóspede para a reserva");
                Hospede h = controlaHospede.procura(codigoHospede);
                if (h != null) {
                    String dataEntrada = Entrada.leiaString("Informe a data de entrada (dd/mm/aaaa)");
                    String dataSaida = Entrada.leiaString("Informe a data de saída (dd/mm/aaaa)");
                    double valorTotal = Entrada.leiaDouble("Informe o valor total da reserva");
                    Reserva r = new Reserva(dataEntrada, dataSaida, valorTotal, h);
                    controlaReserva.salvar(r);
                    System.out.println("Reserva cadastrada com sucesso! Código: " + r.getCodigo());
                } else {
                    System.out.println("Hóspede não encontrado.");
                }

            }
            
            else if (opcao == 12) {
                controlaReserva.imprimir();

            }
            
            else if (opcao == 13) {
                Reserva r = controlaReserva.procura(Entrada.leiaInt("Informe o código da reserva"));
                if (r != null) {
                    r.imprimeAtributos();
                } else {
                    System.out.println("Reserva não encontrada.");
                }

            }
            
            else if (opcao == 14) {
                controlaReserva.imprimir();
                int codigo = Entrada.leiaInt("Informe o código da reserva que deseja editar");
                Reserva r = controlaReserva.procura(codigo);
                if (r != null) {
                    controlaReserva.editar(r);
                    System.out.println("Reserva editada com sucesso!");
                } else {
                    System.out.println("Reserva não encontrada.");
                }

            }
            
            else if (opcao == 15) {
                controlaReserva.imprimir();
                int codigo = Entrada.leiaInt("Informe o código da reserva que deseja excluir");
                Reserva r = controlaReserva.procura(codigo);
                if (r != null) {
                    controlaReserva.excluir(r);
                    System.out.println("Reserva excluída com sucesso!");
                } else {
                    System.out.println("Reserva não encontrada.");
                }

            }
            
            else if (opcao == 16) {
                controlaReserva.imprimir();
                int codigoReserva = Entrada.leiaInt("Informe o código da reserva");
                Reserva r = controlaReserva.procura(codigoReserva);
                if (r != null) {
                    char continuar = 'c';
                    while (continuar == 'c') {
                        controlaQuarto.imprimir();
                        Quarto q = controlaQuarto.procura(Entrada.leiaInt("Informe o código do quarto a adicionar"));
                        if (q != null) {
                            r.adicionarQuarto(q);
                            System.out.println("Quarto adicionado à reserva com sucesso!");
                        } else {
                            System.out.println("Quarto não encontrado.");
                        }
                        continuar = Entrada.leiaChar("Deseja adicionar mais um quarto? [c para continuar / qualquer tecla para sair]");
                    }
                } else {
                    System.out.println("Reserva não encontrada.");
                }
            }
        }

        System.exit(0);
    }
}