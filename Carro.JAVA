package poo; //classe principal

import java.until.Random;

public class Carro{
    int ano;
    String cor;
    
    public Carro(){ //construtor1 usado na classe Ferrari, Fusca e Camaro
        Random gerador = new Random();
        int chassi = gerador.nextInt(1001);
        System.out.println("Chassi: ")
    }
    public Carro (int ano, String cor){ //construtor2 usado no Uno
        this.ano = ano;
        this.cor = cor;
        
    }
    void ligar (){
       System.out.println("engine ON.......");
    }
    void desligar (){
        System.out.println("engine OFF.");
    }
    void acelerar (){
       System.out.println("engine vrumm");
    }
}