package model;
import java.time.LocalDate;
import java.time.Period;

public class Usuario {
    private int idUsuario;
    private String nomeUsuario;
    private String telefoneUsuario;
    private String senhaUsuario;
    private LocalDate dataNascimento;
    private String emailUsuario;
    private String fotoPerfilUsuario;

    public Usuario() {}

    public Usuario(int idUsuario, String nomeUsuario,String telefoneUsuario, String senhaUsuario, LocalDate dataNascimento) {
        this.idUsuario = idUsuario;
        this.nomeUsuario = nomeUsuario;
        this.telefoneUsuario = telefoneUsuario;
        this.senhaUsuario = senhaUsuario;
        this.dataNascimento = dataNascimento;
        this.emailUsuario = null;
        this.fotoPerfilUsuario = null;
    }

    public void trocarSenha(String senhaAtual, String novaSenha) {
        if (senhaAtual.equals(this.senhaUsuario)) {
            this.senhaUsuario = novaSenha;
            System.out.println("Senha alterada com sucesso!");
        } else {
            System.out.println("Senha incorreta! Alteração não realizada.");
        }
    }

    public String getResumoContato() {
        return "ID: " + idUsuario +
                "\nNome: " + nomeUsuario +
                "\nUsuário de maior? " + validarMaioridade() +
                "\nTelefone: " + telefoneUsuario +
                "\nData de nascimento: " + dataNascimento +
                "\nEmail: " + emailUsuario +
                "\nFoto de perfil: " + fotoPerfilUsuario;
    }

    public void removerEmail(Usuario usuario) {
        usuario.setEmailUsuario(null);
    }

    public void atualizarUsuarioCompleto(String nome, String email, String telefone) {
        this.nomeUsuario = nome;
        this.emailUsuario = email;
        this.telefoneUsuario = telefone;
        System.out.println("Usuário atualizado.");
    }

    public boolean validarMaioridade() {
        LocalDate hoje = LocalDate.now();
        int idade = Period.between(dataNascimento, hoje).getYears();
        return idade >= 18;
    }

    public boolean login(String telefone, String senha) {
        return this.telefoneUsuario.equals(telefone) && this.senhaUsuario.equals(senha);
    }

    public void deslogar(Usuario usuario) {
        System.out.println("Usuário deslogado.");
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public String getTelefoneUsuario() {
        return telefoneUsuario;
    }

    public void setTelefoneUsuario(String telefoneUsuario) {
        this.telefoneUsuario = telefoneUsuario;
    }

    public String getSenhaUsuario() {
        return senhaUsuario;
    }

    public void setSenhaUsuario(String senhaUsuario) {
        this.senhaUsuario = senhaUsuario;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getEmailUsuario() {
        return emailUsuario;
    }

    public void setEmailUsuario(String emailUsuario) {
        this.emailUsuario = emailUsuario;
    }

    public String getFotoPerfilUsuario() {
        return fotoPerfilUsuario;
    }

    public void setFotoPerfilUsuario(String fotoPerfilUsuario) {
        this.fotoPerfilUsuario = fotoPerfilUsuario;
    }
}
