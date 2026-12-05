package model;

import java.util.ArrayList;
import java.util.List;

public class Feedback {
    private static List<Feedback> feedbacks = new ArrayList<>();
    private int idFeedback;
    private Usuario usuario;
    private Alerta alerta;
    private Abrigo abrigo;
    private String comentarioFeedback;
    private String midiaFeedback;
    private int ratingFeedback;
    private boolean isAtivo;

    public Feedback(int idFeedback, Usuario usuario,Alerta alerta, Abrigo abrigo, String comentario, String midia) {
        this.idFeedback = idFeedback;
        this.usuario = usuario;
        this.alerta = alerta;
        this.abrigo = abrigo;
        this.comentarioFeedback = comentario;
        this.midiaFeedback = midia;
        this.ratingFeedback = 0;
        this.isAtivo = true;
        feedbacks.add(this);
    }

    public Feedback(int idFeedback, Usuario usuario, int idAlerta, Abrigo abrigo, String comentario) {
        this.idFeedback = idFeedback;
        this.usuario = usuario;
        this.alerta.setIdAlerta(idAlerta);
        this.abrigo = abrigo;
        this.comentarioFeedback = comentario;
        this.midiaFeedback = null;
        this.ratingFeedback = 0;
        this.isAtivo = true;
        feedbacks.add(this);
    }

    public void adicionarMidia(String midia) {
        this.midiaFeedback = midia;
    }

    public String getResumoFeedback() {
        String resumo = "Feedback ativo? " + isAtivo +
                "\nID do feedback: " + idFeedback;

        if (alerta != null) {
            resumo += "\nRefere-se ao alerta de ID: " + alerta.getIdAlerta();
        }

        if (abrigo != null) {
            resumo += "\nRefere-se ao abrigo de ID: " + abrigo.getIdAbrigo();
        }

        resumo += "\nComentário: " + comentarioFeedback +
                "\nMídia: " + (midiaFeedback != null ? midiaFeedback : "Sem mídia") +
                "\nAvaliação: " + ratingFeedback +
                "\nAutor do feedback: " + usuario.getNomeUsuario();

        return resumo;
    }


    public void excluirFeedback() {
        this.isAtivo = false;
    }
    public void excluirMidia() {
        this.midiaFeedback = null;
    }

    public static List<Feedback> getFeedbacks() {
        return feedbacks;
    }

    public static void setFeedbacks(List<Feedback> feedbacks) {
        Feedback.feedbacks = feedbacks;
    }

    public int getIdFeedback() {
        return idFeedback;
    }

    public void setIdFeedback(int idFeedback) {
        this.idFeedback = idFeedback;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Alerta getAlerta() {
        return alerta;
    }

    public void setAlerta(Alerta alerta) {
        this.alerta = alerta;
    }

    public Abrigo getAbrigo() {
        return abrigo;
    }

    public void setAbrigo(Abrigo abrigo) {
        this.abrigo = abrigo;
    }

    public String getComentarioFeedback() {
        return comentarioFeedback;
    }

    public void setComentarioFeedback(String comentarioFeedback) {
        this.comentarioFeedback = comentarioFeedback;
    }

    public String getMidiaFeedback() {
        return midiaFeedback;
    }

    public void setMidiaFeedback(String midiaFeedback) {
        this.midiaFeedback = midiaFeedback;
    }

    public int getRatingFeedback() {
        return ratingFeedback;
    }

    public void setRatingFeedback(int ratingFeedback) {
        this.ratingFeedback = ratingFeedback;
    }

    public boolean isAtivo() {
        return isAtivo;
    }

    public void setAtivo(boolean ativo) {
        isAtivo = ativo;
    }
}
