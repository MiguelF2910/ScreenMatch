package com.mike.screenmatch.modelos;
public class Series extends Titulo{
    int temporadas;
    int episodiosTemporada;
    int minutosEpisodio;

    public int getTemporadas() {
        return temporadas;
    }

    public void setTemporadas(int temporadas) {
        this.temporadas = temporadas;
    }

    public int getEpisodiosTemporada() {
        return episodiosTemporada;
    }

    public void setEpisodiosTemporada(int episodiosTemporada) {
        this.episodiosTemporada = episodiosTemporada;
    }

    public int getMinutosEpisodio() {
        return minutosEpisodio;
    }

    public void setMinutosEpisodio(int minutosEpisodio) {
        this.minutosEpisodio = minutosEpisodio;
    }

    @Override
    public int getDuracionEnMinutos() {
        //return super.duracionEnMinutos();
        return temporadas*episodiosTemporada* minutosEpisodio;
    }
}
