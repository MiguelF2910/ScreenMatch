package com.mikedos.audio;

public class Cancion extends Audio{
    private String album;
    private String genero;
    private String cantante;

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getCantante() {
        return cantante;
    }

    public void setCantante(String cantante) {
        this.cantante = cantante;
    }

    @Override
    public int getClasificacion() {
        //return super.getClasificacion();
        if(getTotalMeGusta()>5000)
            return 8;
        else
            return 4;
    }
}
