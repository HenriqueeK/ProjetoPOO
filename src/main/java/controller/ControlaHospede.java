package controller;

import model.Hospede;
import java.util.ArrayList;
import model.Hospede;

public class ControlaHospede {

    private ArrayList<Hospede> hospedes = new ArrayList();
    private int codigo = 1;

    public void salvar(Hospede hospede) {
        hospede.setCodigo(codigo);
        hospedes.add(hospede);
        codigo++;
    }

    public void imprimir() {
        if (hospedes.isEmpty()) {
            System.out.println("Nenhum hóspede cadastrado.");
            return;
        }
        for (int i = 0; i < hospedes.size(); i++) {
            hospedes.get(i).imprimeAtributos();
        }
    }

    public Hospede procura(int codigo) {
        for (int i = 0; i < hospedes.size(); i++) {
            if (hospedes.get(i).getCodigo() == codigo) {
                return hospedes.get(i);
            }
        }
        return null;
    }

    public void editar(int codigo, String nome, String cpf, String telefone, String email, String dataNascimento) {
        Hospede temp = procura(codigo);
        if (temp != null) {
            temp.setNome(nome);
            temp.setCpf(cpf);
            temp.setTelefone(telefone);
            temp.setEmail(email);
            temp.setDataNascimento(dataNascimento);
        }
    }

    public void excluir(int codigo) {
        Hospede temp = procura(codigo);
        hospedes.remove(temp);
    }

    public void excluir(Hospede hospede) {
        hospedes.remove(hospede);
    }
}