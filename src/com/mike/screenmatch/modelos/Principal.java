package com.mike.screenmatch.modelos;
import com.mike.screenmatch.calculos.FiltroRecomendacion;
import com.mike.screenmatch.calculos.calculadoraDeTiempo;
public class Principal {
    public static void main(String[] args) {
        Pelicula miPelicula = new Pelicula();
        /*miPelicula.nombre = "Encanto";
        miPelicula.fechaDeLanzamiento = 2021;
        miPelicula.duracionEnMinutos = 180;

        miPelicula.muestraFichaTecnica();
        miPelicula.evalua(10);
        miPelicula.evalua(10);

        System.out.println(miPelicula.sumaDeLasEvaluaciones);
        System.out.println(miPelicula.totalDelasEvaluaciones);
        System.out.println(miPelicula.calculaMedia());

        Pelicula otraPelicula = new Pelicula();
        otraPelicula.nombre = "Matrix";
        otraPelicula.fechaDeLanzamiento = 1999;
        otraPelicula.duracionEnMinutos = 180;
*/
        //otraPelicula.muestraFichaTecnica();

        miPelicula.setNombre("Encanto");
        miPelicula.setFechaDeLanzamiento(2021);
        miPelicula.setDuracionEnMinutos(120);
        miPelicula.setIncluidoEnElPlan(true);

        miPelicula.muestraFichaTecnica();
        miPelicula.evalua(10);
        miPelicula.evalua(10);
        miPelicula.evalua(7.8);

        System.out.println(miPelicula.getTotalDelasEvaluaciones());
        System.out.println(miPelicula.calculaMedia());

        Series daredevil= new Series();
        daredevil.setNombre("El hombre sin miedo");
        daredevil.setFechaDeLanzamiento(2015);
        daredevil.setTemporadas(4);
        daredevil.setMinutosEpisodio(50);
        daredevil.setEpisodiosTemporada(15);
        daredevil.muestraFichaTecnica();
        System.out.println(daredevil.getDuracionEnMinutos());

        // generalmente las clases son en singular y en mayusuculas
        calculadoraDeTiempo calculadora = new calculadoraDeTiempo();
        calculadora.incluye(miPelicula);
        calculadora.incluye(daredevil);

        System.out.println(calculadora.getTiempoTotal());


        FiltroRecomendacion filtro= new FiltroRecomendacion();
        filtro.filtrar(miPelicula);

        Episodios episodio = new Episodios();

        episodio.setNumero(1);
        episodio.setNombre("daredevil");
        episodio.setSerie(daredevil);
        episodio.setTotalVisualizaciones(50);


        filtro.filtrar(episodio);
	

//esto de aca es un comentario 

//este es un segundo cambio 


    }
}
