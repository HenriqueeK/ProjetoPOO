/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;

/**
 *
 * @author seu_nome
 */
public class Reserva {

    private int codigo;
    private String dataEntrada;
    private String dataSaida;
    private double valorTotal;
    private Hospede hospede;
    private ArrayList<Quarto> quartos = new ArrayList();

    public Reserva(String dataEntrada, String dataSaida, double valorTotal, Hospede hospede) {
        this.dataEntrada = dataEntrada;
        this.dataSaida = dataSaida;
        this.valorTotal = valorTotal;
        this.hospede = hospede;
    }
    
    public void adicionarQuarto(Quarto quarto) {
        quartos.add(quarto); 
    }
    
    public void removerQuarto(Quarto quarto) {
        quartos.remove(quarto); 
    }

    public int getCodigo() {
        return codigo; 
    }
    
    public void setCodigo(int codigo) {
        this.codigo = codigo; 
    }
    
    public String getDataEntrada() {
        return dataEntrada; 
    }
    
    public void setDataEntrada(String dataEntrada) {
        this.dataEntrada = dataEntrada; 
    }
    
    public String getDataSaida() {
        return dataSaida; 
    }
    
    public void setDataSaida(String dataSaida) {
        this.dataSaida = dataSaida; 
    }
    
    public double getValorTotal() {
        return valorTotal; 
    }
    
    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal; 
    }
    
    public Hospede getHospede() {
        return hospede; 
    }
    
    public void setHospede(Hospede hospede) {
        this.hospede = hospede; 
    }
    
    public ArrayList<Quarto> getQuartos() {
        return quartos; 
    }

    public void imprimeAtributos() {
        System.out.println("Código da Reserva: " + codigo);
        System.out.println("Data de Entrada: " + dataEntrada);
        System.out.println("Data de Saída: " + dataSaida);
        System.out.println("Valor Total: R$ " + valorTotal);
        System.out.println("Hóspede: " + hospede.getNome() + " (CPF: " + hospede.getCpf() + ")");
        System.out.println("Quartos reservados:");
        for (int i = 0; i < this.quartos.size(); i++) {
            Quarto q = quartos.get(i);
            q.imprimeAtributos();
        }
        System.out.println("##");
        
    }
}