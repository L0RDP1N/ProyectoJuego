package proyectojuego;

import processing.core.PApplet;

public class Principal extends PApplet{

    //variables de tamano de ventana
    int vMinimo = 0;
    int vMaximo = 600;

    @Override public void settings(){
        size(600, 600);
    }

    @Override public void setup(){
        frameRate(30);//30 fps para contar el tiempo con frameCount
        textAlign(CENTER, CENTER);
    }

    @Override public void draw(){
        background(75);//fondo gris
        configuraCaracteristicas();
    }

    //proposito: define atributos de dibujo
    void configuraCaracteristicas(){
        fill(255);
        stroke(0);
        strokeWeight(2);
    }

    public static void main(String[] args){
        PApplet.main(Principal.class);
    }
}
