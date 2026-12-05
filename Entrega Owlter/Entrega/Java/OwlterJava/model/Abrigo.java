package model;

public class Abrigo {
    private int idAbrigo;
    private String nomeAbrigo;
    private String descricaoAbrigo;
    private String contatoAbrigo;
    private double longitudeAbrigo;
    private double latitudeAbrigo;

    public String getResumoAbrigo() {
        return "ID: " + idAbrigo +
                "\nNome: " + nomeAbrigo +
                "\nDescrição: " + descricaoAbrigo +
                "\nContato: " + contatoAbrigo +
                "\nLatitude: " + latitudeAbrigo +
                "\nLongitude: " + longitudeAbrigo;
    }

    public int getIdAbrigo() {
        return idAbrigo;
    }

    public void setIdAbrigo(int idAbrigo) {
        this.idAbrigo = idAbrigo;
    }

    public String getNomeAbrigo() {
        return nomeAbrigo;
    }

    public void setNomeAbrigo(String nomeAbrigo) {
        this.nomeAbrigo = nomeAbrigo;
    }

    public String getDescricaoAbrigo() {
        return descricaoAbrigo;
    }

    public void setDescricaoAbrigo(String descricaoAbrigo) {
        this.descricaoAbrigo = descricaoAbrigo;
    }

    public String getContatoAbrigo() {
        return contatoAbrigo;
    }

    public void setContatoAbrigo(String contatoAbrigo) {
        this.contatoAbrigo = contatoAbrigo;
    }

    public double getLongitudeAbrigo() {
        return longitudeAbrigo;
    }

    public void setLongitudeAbrigo(double longitudeAbrigo) {
        this.longitudeAbrigo = longitudeAbrigo;
    }

    public double getLatitudeAbrigo() {
        return latitudeAbrigo;
    }

    public void setLatitudeAbrigo(double latitudeAbrigo) {
        this.latitudeAbrigo = latitudeAbrigo;
    }
}

