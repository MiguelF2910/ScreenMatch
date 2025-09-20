package com.mikedos.audio;

public class MisFavoritos {

    public void adicion(Audio audio)
    {
        if(audio.getClasificacion()>=8)
            System.out.println(audio.getTitulo()+"De los favoritos del momento");
        else
            System.out.println(audio.getTitulo()+"Tambien es uno de los favoritos");


    }
}
