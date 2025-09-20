package com.mikedos.principal;

import com.mikedos.audio.Cancion;
import com.mikedos.audio.MisFavoritos;
import com.mikedos.audio.Podcast;

public class Principal {
    public static void main(String[] args) {
        Cancion miCancion= new Cancion();
        miCancion.setTitulo("The Story");
        miCancion.setCantante("Masato");
        miCancion.setAlbum("VENA II");
        miCancion.setGenero("ROCK");

        Podcast miPodcast = new Podcast();
        miPodcast.setDescripcion("Platicas con Natalia Molina");
        miPodcast.setPresentador("Natalia Molina");
        miPodcast.setTitulo("Ve a terapia");


        for (int i = 0; i < 100; i++) {
            miCancion.meGusta();
        }

        for (int i = 0; i <100000 ; i++) {
            miCancion.reproduccion();
        }

        for (int i = 0; i < 100; i++) {
            miPodcast.meGusta();
        }

        for (int i = 0; i <100000 ; i++) {
            miPodcast.reproduccion();
        }



        System.out.println(miCancion.getTotalReproducciones());
        System.out.println(miCancion.getTotalMeGusta());

        MisFavoritos favoritos = new MisFavoritos();

        favoritos.adicion(miCancion);
        favoritos.adicion(miPodcast);

    }
}
