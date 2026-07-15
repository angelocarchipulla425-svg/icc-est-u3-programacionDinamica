import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Maze
 */
public class Maze {
    private int [][] maze;

    // Inicializamos el constructor con un laberinto de 1 y 0
    // donde únicamente se pueden pasar por los 0 y los 1 serían como barreras
    public Maze() {
        this.maze = new int [] [] {
            {0, 0, 0, 1, 0, 0},
            {1, 1, 0, 1, 0, 1},
            {0, 1, 0, 0, 0, 0},
            {0, 1, 1, 1, 1, 0},
            {0, 0, 0, 0, 0, 0},
            {0, 1, 1, 0, 1, 0},
        };

        Celda inicio = new Celda(0,0);
        Celda fin = new Celda(2, 0);

        Set<Celda> visitados = new LinkedHashSet<>();

        List<Celda> camino = new ArrayList<>();

        

        boolean encontrado = findPath(
            maze,
            inicio,
            fin,
            camino,
            visitados
            );
        
        if (encontrado) {
            System.out.print("\nCamino encontrado: ");
            System.out.println();
            printMazeWithPath(camino);

            System.out.print("\nCeldas del camino: ");
            System.out.print(camino);
        } else {
            System.out.print("\nNo existe un camino.");
        }
    }

    private void printMazeWithPath(List<Celda> camino) {
        for (int i = 0; i < maze.length; i++) {
            for (int j = 0; j < maze[0].length; j++) {
                Celda celdaActual = new Celda(i, j);
                if(camino.contains(celdaActual)) {
                    System.out.print(" * ");
                } else if (maze[i][j] == 1) {
                    System.out.print(" # ");
                } else {
                    System.out.print(" . ");
                }
            }
            System.out.println();
        }
        
    }

    private boolean findPath(int [][] maze, Celda inicio, Celda fin, List<Celda> camino, Set<Celda> visitados) {
        // Agarra las posiciones x e y
        int fila = inicio.getX();
        int columna = inicio.getY();

        // Primer Caso Base
        // Nos verifica que esté dentro del rango del maze 
        // Y que no hayan posiciones no deseadas (negativos)
        if(fila < 0 || fila >= maze.length || columna < 0 || columna >= maze[0].length) {
            return false;
        }

        // Segundo Caso Base
        // Verifica si la posición en la que nos encontramos es 1 (ya que si lo es no podemos pasar)
        if (maze[fila][columna] == 1) {
            return false;
        }

        // Tercer Caso Base
        // Pregunta si las coordenadas inicio son iguales a las del final 
        // (esto nos mostraría que ya llegamos a la posición indicada)
        if (inicio.equals(fin)) {
            camino.add(inicio);
            return true;
        }

        if(visitados.contains(inicio)) {
            //Se agrega a path
            return false;
        }

        visitados.add(inicio);
        camino.add(inicio);



        Celda derecha = new Celda(fila, columna + 1);

        if (findPath(maze, derecha, fin, camino, visitados)) {
            return true;
        }

        Celda abajo = new Celda(fila + 1, columna);

        if (findPath(maze, abajo, fin, camino, visitados)){
            return true;
        }

        Celda izquierda = new Celda(fila, columna - 1);

        if (findPath(maze, izquierda, fin, camino, visitados)) {
            return true;
        }

        Celda arriba = new Celda(fila - 1, columna);

        if (findPath(maze, arriba, fin, camino, visitados)) {
            return true;
        }

        // remueve el camino menos 1
        camino.remove(camino.size() - 1);

        return false;
    }
}
