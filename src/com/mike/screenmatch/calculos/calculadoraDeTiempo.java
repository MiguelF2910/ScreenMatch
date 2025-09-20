package com.mike.screenmatch.calculos;
import com.mike.screenmatch.modelos.*;

public class calculadoraDeTiempo {
    private int tiempoTotal;

/*    public void incluye(Pelicula pelicula)
    {
        tiempoTotal += pelicula.getDuracionEnMinutos();
        // atribuye un valor mediante un objeto
    }
    public void incluye(Series serie)
    {
       tiempoTotal+= serie.getDuracionEnMinutos();
    }
*/
    public void incluye(Titulo titulo)
    {
        this.tiempoTotal+=titulo.getDuracionEnMinutos();
    }
    //no tenemos necesidad de utilizar el setter
    public int getTiempoTotal()
    {
        return  tiempoTotal;
    }

}
