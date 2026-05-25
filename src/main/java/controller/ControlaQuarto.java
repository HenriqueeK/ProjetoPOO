package controller;

import model.Quarto;
import java.util.ArrayList;

public class ControlaQuarto {

    private ArrayList<Quarto> quartos = new ArrayList();
    private int codigo = 1;

    public void salvar(Quarto quarto) {
        quarto.setCodigo(codigo);
        quartos.add(quarto);
        codigo++;
    }

    public void imprimir() {
        if (quartos.isEmpty()) {
            System.out.println("Nenhum quarto cadastrado.");
            return;
        }
        for (int i = 0; i < quartos.size(); i++) {
            quartos.get(i).imprimeAtributos();
        }
    }

    public Quarto procura(int codigo) {
        for (int i = 0; i < quartos.size(); i++) {
            if (quartos.get(i).getCodigo() == codigo) {
                return quartos.get(i);
            }
        }
        return null;
    }

    public void editar(int codigo, String tipo, double precoDiaria, int capacidade, boolean disponivel) {
        Quarto temp = procura(codigo);
        if (temp != null) {
            temp.setTipo(tipo);
            temp.setPrecoDiaria(precoDiaria);
            temp.setCapacidade(capacidade);
            temp.setDisponivel(disponivel);
        }
    }

    public void excluir(int codigo) {
        Quarto temp = procura(codigo);
        quartos.remove(temp);
    }

    public void excluir(Quarto quarto) {
        quartos.remove(quarto);
    }

    public ArrayList<Quarto> getQuartos() {
        return quartos;
    }
}