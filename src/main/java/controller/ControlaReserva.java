package controller;

import java.util.ArrayList;
import model.Reserva;
import apoio.Entrada;

public class ControlaReserva {
    ArrayList<Reserva> listaReservas = new ArrayList();
    int serial = 1;

    public void salvar(Reserva r) {
        r.setCodigo(serial);
        listaReservas.add(r);
        serial += 1;
    }

    public void imprimir() {
        System.out.println("####### Imprimindo reservas #######");
        for (int i = 0; i < listaReservas.size(); i++) {
            listaReservas.get(i).imprimeAtributos();
        }
        System.out.println("####### Finalizando impressão #######");
    }

    public Reserva procura(int codigo) {
        for (int i = 0; i < listaReservas.size(); i++) {
            Reserva r = listaReservas.get(i);
            if (r.getCodigo() == codigo) {
                return r;
            }
        }
        return null;
    }

    public void excluir(Reserva r) {
        listaReservas.remove(r);
    }

    public void editar(Reserva r) {
        r.setDataEntrada(Entrada.leiaString("Informe a data de entrada (dd/mm/aaaa)"));
        r.setDataSaida(Entrada.leiaString("Informe a data de saída (dd/mm/aaaa)"));
        r.setValorTotal(Entrada.leiaDouble("Informe o valor total da reserva"));
    }

    public void sizeArray() {
        System.out.println(listaReservas.size());
    }
}