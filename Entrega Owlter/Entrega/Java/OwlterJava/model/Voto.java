package model;

public class Voto {
    private int idVoto;
    private Usuario usuario;
    private Feedback feedback;

    public void upvote() {
        int valorVoto = feedback.getRatingFeedback();
        valorVoto++;
        feedback.setRatingFeedback(valorVoto);
    }

    public void downvote() {
        int valorVoto = feedback.getRatingFeedback();
        valorVoto --;
        feedback.setRatingFeedback(valorVoto);
    }

    public int getIdVoto() {
        return idVoto;
    }

    public void setIdVoto(int idVoto) {
        this.idVoto = idVoto;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Feedback getFeedback() {
        return feedback;
    }

    public void setFeedback(Feedback feedback) {
        this.feedback = feedback;
    }
}
