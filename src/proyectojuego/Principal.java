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
    int puntos = 0;
    int segundosTotales = 30;
    int frameInicio = 0;

    //estado del juego: 0 inicio, 1 jugando, 2 fin
    int estado = 0;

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
        if( estado == 0 ){
            pantallaInicio();
        }
        else{
            if( estado == 1 ){
                jugar();
            }
            else{
                pantallaFin();
            }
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

    void pantallaInicio(){
        fill(255);
        textSize(48);
        text("Atrapa Cuadros", 300, 200);
        textSize(20);
        text("haz clic en los cuadros para ganar puntos", 300, 280);
        text("tienes " + segundosTotales + " segundos", 300, 320);
        text("haz clic para empezar", 300, 400);
    }

    void jugar(){
        int segundos = Funciones.segundosRestantes(frameCount - frameInicio, segundosTotales, 30);
        int i = 0;
        while( i < quadList.size() ){
            drawQuad(quadList.get(i));
            i++;
        }
        fill(255);
        textSize(24);
        text("puntos: " + puntos, 100, 40);
        text("tiempo: " + segundos, 500, 40);
        //cuando se acaba el tiempo termina el juego
        if( segundos == 0 ){
            estado = 2;
        }
    }

    void pantallaFin(){
        fill(255);
        textSize(48);
        text("Fin del juego", 300, 200);
        textSize(32);
        text("puntos: " + puntos, 300, 280);
        textSize(20);
        text("haz clic para jugar otra vez", 300, 380);
    }

    //proposito: el clic empieza, suma puntos o reinicia
    @Override public void mouseclicked(){
        if( estado == 1 ){
            int i = 0;
            while( i < quadList.size() ){
                HashMap<String, Object> quad = quadList.get(i);
                //si el clic fue en el cuadro suma y mueve
                if( Funciones.isMouseOver(quad, mouseX, mouseY) == true ){
                    puntos++;
                    Funciones.moverCuadro(quad, random(vMinimo, vMaximo - tamanoCuadro), random(margenSuperior, vMaximo - tamanoCuadro));
                }
                i++;
            }
        }
        else{
            puntos = 0;
            crearCuadros();
            frameInicio = frameCount;
            estado = 1;
        }
    }

    public static void main(String[] args){
        PApplet.main(Principal.class);
    }
}
