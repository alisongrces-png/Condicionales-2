package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner leerTeclado=new Scanner(System.in);
        Integer opcionJugador;
        String nombreJugador;
        String ciudadJugador;
        Integer edadJugador;
String purpura="\u001B[35m";

        System.out.println(purpura+"Bienvenido al juego de la oca");
        System.out.println("Cual es tu nombre");
        nombreJugador=leerTeclado.nextLine();

        System.out.println(" En que ciudad se encuentra?");
        ciudadJugador=leerTeclado.nextLine();

        System.out.println("Cual es tu edad?");
        edadJugador=leerTeclado.nextInt();

if (edadJugador>15) {
    System.out.println("Bienvenido al juego");
    System.out.println("Preparate");
    System.out.println("Digita tu opción de juego");
    opcionJugador=leerTeclado.nextInt();
    System.out.println("Elegiste: "+opcionJugador);
    if (opcionJugador==1){
        System.out.println("Escogiste Piedra🥌");
    }
    else if(opcionJugador==2){
        System.out.println("Escogiste Papel📋");
    }
    else if(opcionJugador==3){
        System.out.println("Escogiste Tijera✂");
    }
    else {
        System.out.println("Escogiste una opción invalida");
    }
}else{
    System.out.println("Lo siento,no puedes jugar");
}
        }
    }
