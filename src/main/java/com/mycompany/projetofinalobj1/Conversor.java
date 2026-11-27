/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projetofinalobj1;

/**
 *
 * @author Antonio Casali Ronchini, Fernando Santos Sinoara, Zenon Parelli Bergamo
 */
public class Conversor {

    private double emMetros(String unidade) {
        
        switch (unidade) {
            case "Picômetro":  
                return 0.000000000001;
            case "Nanômetro":  
                return 0.000000001;
            case "Micrômetro": 
                return 0.000001;
            case "Milímetro":  
                return 0.001;
            case "Centímetro": 
                return 0.01;
            case "Decímetro":  
                return 0.1;
            case "Metro":      
                return 1;
            case "Decâmetro":  
                return 10;
            case "Hectômetro": 
                return 100;
            case "Quilômetro": 
                return 1000;
            case "Megâmetro":  
                return 1000000;
            case "Gigâmetro":  
                return 1000000000;
            case "Terâmetro":  
                return 1000000000000d;
            default: throw new IllegalArgumentException("Unidade desconhecida: " + unidade);
        }
        
    }

    private double emGramas(String unidade) {
        switch (unidade) {
            case "Miligrama":  
                return 0.001;
            case "Centigrama": 
                return 0.01;
            case "Decigrama":  
                return 0.1;
            case "Grama":      
                return 1;
            case "Decagrama":  
                return 10;
            case "Hectograma": 
                return 100;
            case "Quilograma": 
                return 1000;
            case "Tonelada":   
                return 1000000;
            default: 
                throw new IllegalArgumentException("Unidade desconhecida: " + unidade);
        }
    }

    public ItemHistorico converterDistancia(double valor, String de, String para) {
        
        if (valor < 0) {
            throw new IllegalArgumentException("A distância não pode ser negativa.");
        }
        
        double resultado = valor * emMetros(de) / emMetros(para);
        
        return new ItemHistorico(valor, de, para, resultado);
    }

    public ItemHistorico converterMassa(double valor, String de, String para) {
        
        if (valor < 0) {
            throw new IllegalArgumentException("A massa não pode ser negativa.");
        }
        
        double resultado = valor * emGramas(de) / emGramas(para);
        
        return new ItemHistorico(valor, de, para, resultado);
    }

    public ItemHistorico converterTemperatura(double valor, String de, String para) {
        
        double celsius;
        
        switch (de) {
            case "Fahrenheit": 
                celsius = (valor - 32) * 5 / 9;
                break;
            case "Kelvin":
                celsius = valor - 273.15;
                break;
            default:           
                celsius = valor;                
        }

        if (celsius < -273.15) {
            throw new IllegalArgumentException("Essa temperatura é menor que o zero absoluto");
        }

        double resultado;
        
        switch (para) {
            case "Fahrenheit": 
                resultado = celsius * 9 / 5 + 32; 
                break;
            case "Kelvin":     
                resultado = celsius + 273.15;     
                break;
            default:           
                resultado = celsius;              
        }
        
        return new ItemHistorico(valor, de, para, resultado);
    }
}