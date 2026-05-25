package controller;

import model.Reserva;
import java.util.ArrayList;

public class ControlaReserva {

    private ArrayList<Reserva> reservas = new ArrayList();
    private int codigo = 1;

    public void salvar(Reserva reserva) {
        reserva.setCodigo(codigo);
        reservas.add(reserva);
        codigo++;
    }

    public void imprimir() {
        if (reservas.isEmpty()) {
            System.out.println("Nenhuma reserva cadastrada.");
            return;
        }
        for (int i = 0; i < reservas.size(); i++) {
            reservas.get(i).imprimeAtributos();
        }
    }

    public Reserva procura(int codigo) {
        for (int i = 0; i < reservas.size(); i++) {
            if (reservas.get(i).getCodigo() == codigo) {
                return reservas.get(i);
            }
        }
        return null;
    }

    public void editar(int codigo, String dataEntrada, String dataSaida, double valorTotal) {
        Reserva temp = procura(codigo);
        if (temp != null) {
            temp.setDataEntrada(dataEntrada);
            temp.setDataSaida(dataSaida);
            temp.setValorTotal(valorTotal);
        }
    }

    public void excluir(int codigo) {
        Reserva temp = procura(codigo);
        reservas.remove(temp);
    }

    public void excluir(Reserva reserva) {
        reservas.remove(reserva);
    }
}