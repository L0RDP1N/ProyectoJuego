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
}
