package proyectojuego;

import java.util.HashMap;

public class Funciones{

    //proposito: crea el mapa con las caracteristicas de un cuadro
    //parametros: posicion x y, tamano y radio de esquinas
    //retorno: hashmap con x, y, width, height y radius
    public static HashMap<String, Object> createQuad(float x, float y, float width, float height, float radius){
        HashMap<String, Object> quad = new HashMap<String, Object>();
        quad.put("x", x);
        quad.put("y", y);
        quad.put("width", width);
        quad.put("height", height);
        quad.put("radius", radius);
        return quad;
    }

    //proposito: revisa si el mouse esta encima de un cuadro
    //parametros: el cuadro y la posicion del mouse
    //retorno: true si el mouse esta dentro, si no false
    public static boolean isMouseOver(HashMap<String, Object> quad, float ratonX, float ratonY){
        //casting de Object a Float para poder hacer operaciones
        float x = (Float) quad.get("x");
        float y = (Float) quad.get("y");
        float ancho = (Float) quad.get("width");
        float alto = (Float) quad.get("height");
        boolean isInRangeX = (ratonX > x && ratonX <= x + ancho);
        boolean isInRangeY = (ratonY > y && ratonY <= y + alto);
        return (isInRangeX && isInRangeY);
    }

    //proposito: cambia la posicion de un cuadro
    //parametros: el cuadro y su nueva posicion
    public static void moverCuadro(HashMap<String, Object> quad, float nuevaX, float nuevaY){
        quad.put("x", nuevaX);
        quad.put("y", nuevaY);
    }

    //proposito: calcula los segundos que faltan para terminar
    //parametros: frames pasados, segundos totales y fps
    //retorno: segundos restantes (0 si ya se acabo el tiempo)
    public static int segundosRestantes(int frames, int segundosTotales, int fps){
        int restantes = segundosTotales - frames / fps;
        if( restantes < 0 ){
            restantes = 0;
        }
        return restantes;
    }
}
