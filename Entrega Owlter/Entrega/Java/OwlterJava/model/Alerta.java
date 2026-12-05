package model;

public class Alerta {
    private int idAlerta;
    private Usuario usuario;
    private Categoria categoria;
    private double latitudeAlerta;
    private double longitudeAlerta;
    private int severidadeAlerta;
    private String descricaoAlerta;
    private boolean isAtivo;

    // Construtor corrigido para inicializar categoria e isAtivo
    public Alerta(int idAlerta, int idCategoria, double latitude, double longitude, int severidade, String descricao) {
        this.idAlerta = idAlerta;
        // Inicializa categoria com valores padrão, pode ser ajustado para incluir nome e descrição reais se tiver
        this.categoria = new Categoria(idCategoria, "Categoria padrão", "Descrição padrão da categoria");
        this.longitudeAlerta = longitude;
        this.latitudeAlerta = latitude;
        this.severidadeAlerta = severidade;
        this.descricaoAlerta = descricao;
        this.isAtivo = true;
    }

    public Alerta(int idAlerta, Usuario usuario, Categoria categoria, double latitude, double longitude, int severidade) {
        this.idAlerta = idAlerta;
        this.usuario = usuario;
        this.categoria = categoria;
        this.latitudeAlerta = latitude;
        this.longitudeAlerta = longitude;
        this.severidadeAlerta = severidade;
        this.descricaoAlerta = "";
        this.isAtivo = true;
    }


    public void setPosicao(double latitudeAlerta, double longitudeAlerta) {
        this.latitudeAlerta = latitudeAlerta;
        this.longitudeAlerta = longitudeAlerta;
    }

    public String getPosicao() {
        return "Latitude: " + latitudeAlerta +
                "\nLongitude: " + longitudeAlerta;
    }

    public String getResumoAlerta() {
        return "Alerta ativo? " + isAtivo +
                "\nID: " + idAlerta +
                "\nCategoria: " + categoria.getNomeCategoria() +
                "\nLatitude: " + latitudeAlerta +
                "\nLongitude: " + longitudeAlerta +
                "\nGrau de severidade: " + severidadeAlerta +
                "\nDescrição: " + descricaoAlerta +
                "\nAlerta criado por: " + (usuario != null ? usuario.getNomeUsuario() : "Desconhecido");
    }

    public void excluirAlerta() {
        this.isAtivo = false;
    }

    public void excluirDescicao() {
        this.descricaoAlerta = "";
    }

    public int getIdAlerta() {
        return idAlerta;
    }

    public void setIdAlerta(int idAlerta) {
        this.idAlerta = idAlerta;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public double getLatitudeAlerta() {
        return latitudeAlerta;
    }

    public void setLatitudeAlerta(double latitudeAlerta) {
        this.latitudeAlerta = latitudeAlerta;
    }

    public double getLongitudeAlerta() {
        return longitudeAlerta;
    }

    public void setLongitudeAlerta(double longitudeAlerta) {
        this.longitudeAlerta = longitudeAlerta;
    }

    public int getSeveridadeAlerta() {
        return severidadeAlerta;
    }

    public void setSeveridadeAlerta(int severidadeAlerta) {
        this.severidadeAlerta = severidadeAlerta;
    }

    public String getDescricaoAlerta() {
        return descricaoAlerta;
    }

    public void setDescricaoAlerta(String descricaoAlerta) {
        this.descricaoAlerta = descricaoAlerta;
    }

    public boolean isAtivo() {
        return isAtivo;
    }

    public void setAtivo(boolean ativo) {
        this.isAtivo = ativo;
    }
}

