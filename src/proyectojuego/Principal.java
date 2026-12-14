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
        int i = 0;
        while( i < quadList.size() ){
            drawQuad(quadList.get(i));
            i++;
        }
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

    //proposito: dibuja cuadro rojo con mouse encima, si no verde
    //parametros: quad es el cuadro que se dibuja
    void drawQuad(HashMap<String, Object> quad){
        //casting de Object a Float para usar los valores
        float x = (Float) quad.get("x");
        float y = (Float) quad.get("y");
        float ancho = (Float) quad.get("width");
        float alto = (Float) quad.get("height");
        float radio = (Float) quad.get("radius");
        if( Funciones.isMouseOver(quad, mouseX, mouseY) == true ){
            fill(255, 0, 0);
        }
        else{
            fill(0, 200, 90);
        }
        rect(x, y, ancho, alto, radio);
    }

    public static void main(String[] args){
        PApplet.main(Principal.class);
    }
}
