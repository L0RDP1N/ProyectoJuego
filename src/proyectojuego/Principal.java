package proyectojuego;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import processing.core.PApplet;

public class Principal extends PApplet{

    //variables de tamano de ventana
    int vMinimo = 0;
    int vMaximo = 600;
    int margenSuperior = 80;

    //variables del juego
    List<HashMap<String, Object>> quadList = new ArrayList<HashMap<String, Object>>();
    int totalCuadros = 4;
    int tamanoCuadro = 60;

    @Override public void settings(){
        size(600, 600);
    }

    @Override public void setup(){
        frameRate(30);//30 fps para contar el tiempo con frameCount
        textAlign(CENTER, CENTER);
        crearCuadros();
    }

    @Override public void draw(){
        background(75);//fondo gris
        configuraCaracteristicas();
    }

    //proposito: llena la lista con cuadros en posiciones al azar
    void crearCuadros(){
        quadList = new ArrayList<HashMap<String, Object>>();
        int i = 0;
        while( i < totalCuadros ){
            float x = random(vMinimo, vMaximo - tamanoCuadro);
            float y = random(margenSuperior, vMaximo - tamanoCuadro);
            quadList.add(Funciones.createQuad(x, y, tamanoCuadro, tamanoCuadro, 10));
            i++;
        }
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
