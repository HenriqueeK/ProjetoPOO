package controller;

import java.util.ArrayList;
import model.Quarto;
import apoio.Entrada;

public class ControlaQuarto {
    ArrayList<Quarto> listaQuartos = new ArrayList();
    int serial = 1;

    public void salvar(Quarto q) {
        q.setCodigo(serial);
        listaQuartos.add(q);
        serial += 1;
    }

    public void imprimir() {
        System.out.println("Imprimindo quartos");
        for (int i = 0; i < listaQuartos.size(); i++) {
            listaQuartos.get(i).imprimeAtributos();
        }
        System.out.println("Finalizando impressão dos quartos");
    }

    public Quarto procura(int codigo) {
        for (int i = 0; i < listaQuartos.size(); i++) {
            Quarto q = listaQuartos.get(i);
            if (q.getCodigo() == codigo) {
                return q;
            }
        }
        return null;
    }

    public void excluir(Quarto q) {
        listaQuartos.remove(q);
    }

    public void editar(Quarto q) {
        q.setTipo(Entrada.leiaString("Informe o tipo do quarto"));
        q.setPrecoDiaria(Entrada.leiaDouble("Informe o preço da diária"));
        q.setCapacidade(Entrada.leiaInt("Informe a capacidade do quarto"));
        q.setDisponivel(Entrada.leiaBoolean("O quarto está disponível? (true/false)"));
    }

    public void sizeArray() {
        System.out.println(listaQuartos.size());
    }

    public ArrayList<Quarto> getQuartos() {
        return listaQuartos;
    }
}