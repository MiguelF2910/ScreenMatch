package com.mike.screenmatch.calculos;

public class FiltroRecomendacion {

    public void filtrar(Clasificacion clasificacion)
    {
        if(clasificacion.getClasificacion()>=4)
            System.out.println("Muy bien evaluado en el momento");
        else if (clasificacion.getClasificacion()>=2)
            System.out.println("populares del momento");
        else
            System.out.println("Coloca en tu lista para verlo despues");


    }

}


