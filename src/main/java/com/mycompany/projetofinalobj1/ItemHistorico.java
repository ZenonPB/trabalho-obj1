/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projetofinalobj1;

/**
 *
 * @author Antonio Casali Ronchini, Fernando Santos Sinoara, Zenon Parelli Bergamo
 */
public class ItemHistorico {
    private double valor;
    private String de;
    private String para;
    private double resultado;

    public ItemHistorico(double valor, String de, String para, double resultado) {
        this.valor = valor;
        this.de = de;
        this.para = para;
        this.resultado = resultado;
    }

    public double getValor() {
        return valor;
    }

    public String getDe() {
        return de;
    }

    public String getPara() {
        return para;
    }

    public double getResultado() {
        return resultado;
    }
    
    @Override
    public String toString() {
        return valor + " " + de + " = " + resultado + " " + para;
    }
    
}
