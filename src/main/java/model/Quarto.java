/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author seu_nome
 */
public class Quarto {

    private int codigo;
    private int numero;
    private String tipo;
    private double precoDiaria;
    private int capacidade;
    private boolean disponivel;

    public Quarto(int numero, String tipo, double precoDiaria, int capacidade, boolean disponivel) {
        this.numero = numero;
        this.tipo = tipo;
        this.precoDiaria = precoDiaria;
        this.capacidade = capacidade;
        this.disponivel = disponivel;
    }

    public int getCodigo() {
        return codigo; 
    }
    
    public void setCodigo(int codigo) {
        this.codigo = codigo; 
    }
    
    public int getNumero() {
        return numero; 
    }
    
    public void setNumero(int numero) {
        this.numero = numero; 
    }
    
    public String getTipo() {
        return tipo; 
    }
    
    public void setTipo(String tipo) {
        this.tipo = tipo; 
    }
    
    public double getPrecoDiaria() {
        return precoDiaria; 
    }
    
    public void setPrecoDiaria(double precoDiaria) {
        this.precoDiaria = precoDiaria; 
    }
    
    public int getCapacidade() {
        return capacidade; 
    }
    
    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade; 
    }
    
    public boolean isDisponivel() {
        return disponivel; 
    }
    
    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel; 
    }

    public void imprimeAtributos() {
        System.out.println("Código: " + codigo);
        System.out.println("Número do Quarto: " + numero);
        System.out.println("Tipo: " + tipo);
        System.out.println("Preço da Diária: R$ " + precoDiaria);
        System.out.println("Capacidade: " + capacidade + " pessoa(s)");
        System.out.println("Disponível: " + (disponivel ? "Sim" : "Não"));
    }
}