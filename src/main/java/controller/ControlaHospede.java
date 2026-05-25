package controller;

import java.util.ArrayList;
import model.Hospede;
import apoio.Entrada;

public class ControlaHospede {
    ArrayList<Hospede> listaHospedes = new ArrayList();
    int serial = 1;

    public void salvar(Hospede h) {
        h.setCodigo(serial);
        listaHospedes.add(h);
        serial += 1;
    }

    public void imprimir() {
        System.out.println("Imprimindo hóspedes");
        for (int i = 0; i < listaHospedes.size(); i++) {
            listaHospedes.get(i).imprimeAtributos();
        }
        System.out.println("Finalizando impressão");
    }

    public Hospede procura(int codigo) {
        for (int i = 0; i < listaHospedes.size(); i++) {
            Hospede h = listaHospedes.get(i);
            if (h.getCodigo() == codigo) {
                return h;
            }
        }
        return null;
    }

    public void excluir(Hospede h) {
        listaHospedes.remove(h);
    }

    public void editar(Hospede h) {
        h.setNome(Entrada.leiaString("Informe o nome do hóspede"));
        h.setCpf(Entrada.leiaString("Informe o CPF do hóspede"));
        h.setTelefone(Entrada.leiaString("Informe o telefone do hóspede"));
        h.setEmail(Entrada.leiaString("Informe o email do hóspede"));
        h.setDataNascimento(Entrada.leiaString("Informe a data de nascimento (dd/mm/aaaa)"));
    }

    public void sizeArray() {
        System.out.println(listaHospedes.size());
    }
}