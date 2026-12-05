package model;

public class Categoria {
    private int idCategoria;
    private String nomeCategoria;
    private String descricaoPadraoCategoria;

    public Categoria(int idCategoria, String nomeCategoria, String descricaoPadraoCategoria) {
        this.idCategoria = idCategoria;
        this.nomeCategoria = nomeCategoria;
        this.descricaoPadraoCategoria = descricaoPadraoCategoria;
    }

    public String getResumoCategoria() {
        return "ID: " + idCategoria +
                "\nCategoria: " + nomeCategoria +
                "\nDescrição: " + descricaoPadraoCategoria;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getNomeCategoria() {
        return nomeCategoria;
    }

    public void setNomeCategoria(String nomeCategoria) {
        this.nomeCategoria = nomeCategoria;
    }

    public String getDescricaoPadraoCategoria() {
        return descricaoPadraoCategoria;
    }

    public void setDescricaoPadraoCategoria(String descricaoPadraoCategoria) {
        this.descricaoPadraoCategoria = descricaoPadraoCategoria;
    }
}
