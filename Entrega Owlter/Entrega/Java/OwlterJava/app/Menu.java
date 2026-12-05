package app;

// Cadastrar um usuario, logar usuario, trocar senha usuario, mostrar informações usuario, remover email, atualizar nome email e telefone, deslogar
// Postar alerta, excluir alerta, alterar um alerta, listar os alertas existentes, mostrar informações de um alerta
// Postar feedback em um post, excluir feedback, votar (up or downvote) em um feedback, checar informações sobre um feedback, adicionar ou remover midia ao feedback

import model.Categoria;
import model.Usuario;
import model.Abrigo;
import model.Feedback;
import model.Alerta;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Menu {
    public static void main(String[] args) {
        List<Alerta> alertas = new ArrayList<>();
        boolean usuarioLogado = false;
//        Usuario usuario = null;
        Categoria inundacao = new Categoria(1, "Inundação", "Área inundada.");
        LocalDate ano = LocalDate.parse("2005-06-25");
        Usuario usuario = new Usuario(1, "Samuel", "35991098870", "banana", ano);
        Scanner sc = new Scanner(System.in);
        int opcao = -1;

        do {
            System.out.println("\nOwlter:" );
            System.out.println("1. Gerenciar usuário" );
            System.out.println("2. Gerenciar alertas");
            System.out.println("3. Gerenciar feedbacks");
            System.out.println("0. Sair" );
            System.out.print("Escolha uma opção: " );
            opcao = sc.nextInt();

            switch (opcao) {
                case 1: // Usuário
                    do {
                        System.out.println("\nGerenciar usuário: ");
                        System.out.println("1. Cadastrar usuário");
                        System.out.println("2. Logar");
                        System.out.println("3. Mostrar informações usuário");
                        System.out.println("4. Trocar senha do usuário");
                        System.out.println("5. Adicionar email");
                        System.out.println("6. Remover email");
                        System.out.println("7. Atualização geral de dados");
                        System.out.println("8. Deslogar");
                        System.out.println("0. Voltar para o último menu");
                        System.out.print("Escolha uma opção: ");
                        opcao = sc.nextInt();

                        switch (opcao) {
                            case 1: // Cadastrar usuario
                                try {
                                    sc.nextLine(); // Limpa a quebra de linha pendente
                                    System.out.print("Digite o ID do usuário: ");
                                    int id = sc.nextInt();
                                    sc.nextLine(); // Limpa a quebra de linha

                                    System.out.print("Digite o nome do usuário: ");
                                    String nome = sc.nextLine();

                                    System.out.print("Digite seu telefone: ");
                                    String telefone = sc.nextLine();

                                    System.out.print("Digite sua senha: ");
                                    String senha = sc.nextLine();

                                    System.out.print("Digite sua data de nascimento no formato aaaa-MM-dd: ");
                                    LocalDate dataNascimento = LocalDate.parse(sc.nextLine());

                                    System.out.print("Digite seu email: ");
                                    String email = sc.nextLine();

                                    System.out.print("Insira o URL para sua foto de perfil (pressione Enter para pular): ");
                                    String fotoPerfil = sc.nextLine();

                                    // Cria o usuário
                                    usuario = new Usuario(id, nome, telefone, senha, dataNascimento);
                                    usuario.setEmailUsuario(email);
                                    if (!fotoPerfil.isEmpty()) {
                                        usuario.setFotoPerfilUsuario(fotoPerfil);
                                    }

                                    System.out.println("Usuário cadastrado com sucesso!");


                                } catch (NumberFormatException e) {
                                    System.out.println("Erro: Você digitou um número inválido.");
                                } catch (DateTimeParseException e) {
                                    System.out.println("Erro: Data inválida! Use o formato aaaa-MM-dd (ex: 2000-12-31).");
                                } catch (Exception e) {
                                    System.out.println("Erro inesperado: " + e.getMessage());
                                }
                                break;

                            case 2: // Login
                                try {
                                    sc.nextLine(); // Limpar o buffer
                                    System.out.print("Digite seu telefone: ");
                                    String telefoneLogin = sc.nextLine();

                                    System.out.print("Digite sua senha: ");
                                    String senhaLogin = sc.nextLine();

                                    if (usuario != null) {
                                        boolean logado = usuario.login(telefoneLogin, senhaLogin);
                                        if (logado) {
                                            System.out.println("Login realizado com sucesso!");
                                        } else {
                                            System.out.println("Telefone ou senha incorretos!");
                                        }
                                    } else {
                                        System.out.println("Nenhum usuário cadastrado ainda.");
                                    }

                                } catch (NullPointerException e) {
                                    System.out.println("Erro: Nenhum usuário cadastrado ainda.");
                                } catch (Exception e) {
                                    System.out.println("Erro inesperado ao tentar fazer login: " + e.getMessage());
                                }
                                break;

                            case 3: // Mostrar informações do usuario
                                try {
                                    if (usuario != null) {
                                        System.out.println("\nInformações do usuário:");
                                        System.out.println(usuario.getResumoContato());
                                    } else {
                                        System.out.println("Nenhum usuário cadastrado ainda.");
                                    }

                                } catch (Exception e) {
                                    System.out.println("Erro ao exibir informações do usuário: " + e.getMessage());
                                }
                                break;
                            case 4: // Trocar senha do usuario
                                try {
                                    if (usuario != null) {
                                        sc.nextLine(); // Limpar buffer
                                        System.out.print("Digite a senha atual: ");
                                        String senhaAtual = sc.nextLine();

                                        System.out.print("Digite a nova senha: ");
                                        String novaSenha = sc.nextLine();

                                        usuario.trocarSenha(senhaAtual, novaSenha);
                                    } else {
                                        System.out.println("Nenhum usuário está logado. Faça login primeiro.");
                                    }

                                } catch (Exception e) {
                                    System.out.println("Erro ao tentar trocar a senha: " + e.getMessage());
                                }
                                break;
                            case 5: // Adicionar email
                                try {
                                    if (usuario != null) {
                                        sc.nextLine(); // Limpar o buffer
                                        System.out.print("Digite o e-mail a ser adicionado: ");
                                        String novoEmail = sc.nextLine();

                                        usuario.setEmailUsuario(novoEmail);
                                        System.out.println("E-mail adicionado com sucesso.");
                                    } else {
                                        System.out.println("Nenhum usuário está logado. Faça login primeiro.");
                                    }

                                } catch (Exception e) {
                                    System.out.println("Erro ao adicionar o e-mail: " + e.getMessage());
                                }
                                break;
                            case 6: // remover email
                                try {
                                    if (usuario != null) {
                                        if (usuario.getEmailUsuario() != null) {
                                            usuario.removerEmail(usuario);
                                            System.out.println("E-mail removido com sucesso.");
                                        } else {
                                            System.out.println("Este usuário não possui e-mail cadastrado.");
                                        }
                                    } else {
                                        System.out.println("Nenhum usuário está logado. Faça login primeiro.");
                                    }

                                } catch (Exception e) {
                                    System.out.println("Erro ao remover o e-mail: " + e.getMessage());
                                }
                                break;
                            case 7:
                                try {
                                    if (usuario != null) {
                                        sc.nextLine(); // Limpa o buffer
                                        System.out.print("Digite o novo nome: ");
                                        String novoNome = sc.nextLine();

                                        System.out.print("Digite o novo telefone: ");
                                        String novoTelefone = sc.nextLine();

                                        System.out.print("Digite o novo e-mail: ");
                                        String novoEmail = sc.nextLine();

                                        usuario.atualizarUsuarioCompleto(novoNome, novoEmail, novoTelefone);
                                    } else {
                                        System.out.println("Nenhum usuário está logado. Faça login primeiro.");
                                    }

                                } catch (Exception e) {
                                    System.out.println("Erro ao atualizar os dados do usuário: " + e.getMessage());
                                }
                                break;
                            case 8: // Deslogar
                                if (usuarioLogado) {
                                    usuarioLogado = false;
                                    System.out.println("Usuário deslogado com sucesso.");
                                } else {
                                    System.out.println("Nenhum usuário está logado.");
                                }
                                break;
                            default:
                                System.out.println("Opção inválida!");
                                sc.nextLine();
                        }
                    } while (opcao != 0);
                    opcao = -1;
                    break;
                case 2:
                    do {
                        System.out.println("\nGerenciar Alertas: ");
                        System.out.println("1. Postar alerta");
                        System.out.println("2. Excluir alerta");
                        System.out.println("3. Alterar alerta");
                        System.out.println("4. Listar alertas");
                        System.out.println("5. Detalhes do alerta");
                        System.out.println("0. Voltar para o último menu");
                        System.out.print("Escolha uma opção: ");
                        opcao = sc.nextInt();

                        switch (opcao) {
                            case 1: // Postar alerta
                                try {
                                    sc.nextLine(); // Limpar o buffer

                                    if (usuario == null) {
                                        System.out.println("Você precisa estar logado para postar um alerta.");
                                        break;
                                    }

                                    System.out.print("Digite o ID do alerta: ");
                                    int idAlerta = sc.nextInt();

                                    // Aqui você deve ter uma maneira de listar as categorias disponíveis
                                    System.out.println("Escolha uma categoria (ex.: 1. inundação): ");
                                    int idCategoria = sc.nextInt(); // Aqui você deve capturar a categoria escolhida

                                    System.out.print("Digite a latitude do alerta: ");
                                    double latitude = sc.nextDouble();

                                    System.out.print("Digite a longitude do alerta: ");
                                    double longitude = sc.nextDouble();

                                    System.out.print("Digite o grau de severidade (1-10): ");
                                    int severidade = sc.nextInt();

                                    sc.nextLine(); // Limpar o buffer
                                    System.out.print("Digite uma descrição para o alerta: ");
                                    String descricao = sc.nextLine();

                                    // Cria o alerta
                                    Alerta alerta = new Alerta(idAlerta, idCategoria, latitude, longitude, severidade, descricao);
                                    alerta.setUsuario(usuario);
                                    alertas.add(alerta);

                                    System.out.println("Alerta postado com sucesso!");

                                } catch (Exception e) {
                                    System.out.println("Erro ao postar alerta: " + e.getMessage());
                                }
                                break;
                            case 2: // Excluir alerta
                                try {
                                    sc.nextLine(); // Clear buffer

                                    if (usuario == null) {
                                        System.out.println("Você precisa estar logado para excluir um alerta.");
                                        break;
                                    }

                                    if (alertas.isEmpty()) {
                                        System.out.println("Nenhum alerta cadastrado para exclusão.");
                                        break;
                                    }

                                    System.out.print("Digite o ID do alerta que deseja excluir: ");
                                    int idExcluir = sc.nextInt();

                                    boolean encontrado = false;

                                    for (Alerta alerta : alertas) {
                                        if (alerta.getIdAlerta() == idExcluir && alerta.isAtivo()) {
                                            alerta.excluirAlerta(); // Deactivate the alert
                                            System.out.println("Alerta ID " + idExcluir + " excluído com sucesso.");
                                            encontrado = true;
                                            break;
                                        }
                                    }

                                    if (!encontrado) {
                                        System.out.println("Alerta com ID " + idExcluir + " não encontrado ou já está inativo.");
                                    }

                                } catch (Exception e) {
                                    System.out.println("Erro ao excluir alerta: " + e.getMessage());
                                    sc.nextLine(); // Clear invalid input if needed
                                }
                                break;
                            case 3: // Alterar alerta
                                try {
                                    sc.nextLine(); // Clear buffer

                                    if (usuario == null) {
                                        System.out.println("Você precisa estar logado para alterar um alerta.");
                                        break;
                                    }

                                    if (alertas.isEmpty()) {
                                        System.out.println("Nenhum alerta cadastrado para alteração.");
                                        break;
                                    }

                                    System.out.print("Digite o ID do alerta que deseja alterar: ");
                                    int idAlterar = sc.nextInt();

                                    Alerta alertaEncontrado = null;

                                    for (Alerta alerta : alertas) {
                                        if (alerta.getIdAlerta() == idAlterar && alerta.isAtivo()) {
                                            alertaEncontrado = alerta;
                                            break;
                                        }
                                    }

                                    if (alertaEncontrado == null) {
                                        System.out.println("Alerta com ID " + idAlterar + " não encontrado ou está inativo.");
                                        break;
                                    }

                                    System.out.print("Digite o novo ID da categoria do alerta: ");
                                    int novoIdCategoria = sc.nextInt();

                                    System.out.print("Digite a nova latitude do alerta: ");
                                    double novaLatitude = sc.nextDouble();

                                    System.out.print("Digite a nova longitude do alerta: ");
                                    double novaLongitude = sc.nextDouble();

                                    System.out.print("Digite o novo grau de severidade (1-10): ");
                                    int novaSeveridade = sc.nextInt();

                                    sc.nextLine(); // Clear buffer before reading description
                                    System.out.print("Digite a nova descrição para o alerta: ");
                                    String novaDescricao = sc.nextLine();

                                    // Atualiza os dados do alerta
                                    alertaEncontrado.setCategoria(inundacao);
                                    alertaEncontrado.setLatitudeAlerta(novaLatitude);
                                    alertaEncontrado.setLongitudeAlerta(novaLongitude);
                                    alertaEncontrado.setSeveridadeAlerta(novaSeveridade);
                                    alertaEncontrado.setDescricaoAlerta(novaDescricao);

                                    System.out.println("Alerta ID " + idAlterar + " atualizado com sucesso!");

                                } catch (Exception e) {
                                    System.out.println("Erro ao alterar alerta: " + e.getMessage());
                                    sc.nextLine(); // Clear buffer in case of invalid input
                                }
                                break;
                            case 4: // Listar alertas
                                try {
                                    if (usuario == null) {
                                        System.out.println("Você precisa estar logado para listar os alertas.");
                                        break;
                                    }

                                    if (alertas.isEmpty()) {
                                        System.out.println("Nenhum alerta cadastrado.");
                                        break;
                                    }

                                    System.out.println("\nLista de alertas ativos:");

                                    boolean encontrouAtivos = false;
                                    for (Alerta alerta : alertas) {
                                        if (alerta.isAtivo()) {
                                            System.out.println("------------------------------");
                                            System.out.println(alerta.getResumoAlerta());
                                            encontrouAtivos = true;
                                        }
                                    }

                                    if (!encontrouAtivos) {
                                        System.out.println("Nenhum alerta ativo encontrado.");
                                    }

                                } catch (Exception e) {
                                    System.out.println("Erro ao listar os alertas: " + e.getMessage());
                                }
                                break;
                            case 5: // Detalhes do alerta
                                try {
                                    if (usuario == null) {
                                        System.out.println("Você precisa estar logado para ver os detalhes dos alertas.");
                                        break;
                                    }

                                    if (alertas.isEmpty()) {
                                        System.out.println("Nenhum alerta cadastrado.");
                                        break;
                                    }

                                    sc.nextLine(); // Clear buffer before input
                                    System.out.print("Digite o ID do alerta para ver os detalhes: ");
                                    int idDetalhes = sc.nextInt();

                                    Alerta alertaSelecionado = null;

                                    for (Alerta alerta : alertas) {
                                        if (alerta.getIdAlerta() == idDetalhes) {
                                            alertaSelecionado = alerta;
                                            break;
                                        }
                                    }

                                    if (alertaSelecionado == null) {
                                        System.out.println("Alerta com ID " + idDetalhes + " não encontrado.");
                                        break;
                                    }

                                    System.out.println("\n---------- Detalhes do Alerta ----------");
                                    System.out.println("ID: " + alertaSelecionado.getIdAlerta());
                                    System.out.println("Ativo: " + (alertaSelecionado.isAtivo() ? "Sim" : "Não"));
                                    System.out.println("Categoria: " + alertaSelecionado.getCategoria().getNomeCategoria());
                                    System.out.println(alertaSelecionado.getPosicao());
                                    System.out.println("Grau de Severidade: " + alertaSelecionado.getSeveridadeAlerta());
                                    System.out.println("Descrição: " + (alertaSelecionado.getDescricaoAlerta().isEmpty() ? "Sem descrição" : alertaSelecionado.getDescricaoAlerta()));
                                    System.out.println("Criado por: " + alertaSelecionado.getUsuario().getNomeUsuario());
                                    System.out.println("----------------------------------------");

                                } catch (Exception e) {
                                    System.out.println("Erro ao obter detalhes do alerta: " + e.getMessage());
                                    sc.nextLine(); // Clear buffer in case of invalid input
                                }
                                break;
                            default:
                                System.out.println("Opção inválida!");
                                sc.nextLine();
                        }
                    } while (opcao != 0);
                    opcao = -1;
                    break;
                case 3: // Gerenciar Feedbacks
                    do {
                        System.out.println("\nGerenciar Feedbacks: ");
                        System.out.println("1. Postar Feedback");
                        System.out.println("2. Excluir Feedback");
                        System.out.println("3. Alterar Feedback");
                        System.out.println("4. Checar informações de Feedback");
                        System.out.println("5. Dar up ou downvote a um Feedback");
                        System.out.println("6. Adicionar mídia ao Feedback");
                        System.out.println("7. Remover mídia do Feedback");
                        System.out.println("0. Voltar para o último menu");
                        System.out.print("Escolha uma opção: ");
                        opcao = sc.nextInt();

                        switch (opcao) {
                            case 1: // Postar Feedback
                                try {
                                    sc.nextLine(); // Limpar o buffer

                                    if (usuario == null) {
                                        System.out.println("Você precisa estar logado para postar um feedback.");
                                        break;
                                    }

                                    System.out.print("Digite o ID do feedback: ");
                                    int idFeedback = sc.nextInt();

                                    System.out.print("Digite o ID do alerta relacionado: ");
                                    int idAlerta = sc.nextInt();

                                    // Procurar alerta correspondente
                                    Alerta alertaRelacionado = null;
                                    for (Alerta alerta : alertas) {
                                        if (alerta.getIdAlerta() == idAlerta) {
                                            alertaRelacionado = alerta;
                                            break;
                                        }
                                    }

                                    if (alertaRelacionado == null) {
                                        System.out.println("Alerta com ID " + idAlerta + " não encontrado.");
                                        break;
                                    }

                                    sc.nextLine(); // Limpar o buffer
                                    System.out.print("Digite seu comentário: ");
                                    String comentario = sc.nextLine();

                                    System.out.print("Digite a URL da mídia (pressione Enter para pular): ");
                                    String midia = sc.nextLine();

                                    // Criar o feedback com o alerta encontrado
                                    Feedback feedback = new Feedback(idFeedback, usuario, alertaRelacionado, null, comentario, midia);
                                    System.out.println("Feedback postado com sucesso!");

                                } catch (Exception e) {
                                    System.out.println("Erro ao postar feedback: " + e.getMessage());
                                }
                                break;

                            case 2: // Excluir Feedback
                                try {
                                    sc.nextLine(); // Limpar o buffer

                                    if (usuario == null) {
                                        System.out.println("Você precisa estar logado para excluir um feedback.");
                                        break;
                                    }

                                    System.out.print("Digite o ID do feedback que deseja excluir: ");
                                    int idExcluirFeedback = sc.nextInt();

                                    Feedback feedbackEncontrado = null;

                                    for (Feedback feedback : Feedback.getFeedbacks()) {
                                        if (feedback.getIdFeedback() == idExcluirFeedback && feedback.getUsuario().equals(usuario)) {
                                            feedbackEncontrado = feedback;
                                            break;
                                        }
                                    }

                                    if (feedbackEncontrado != null) {
                                        feedbackEncontrado.excluirFeedback();
                                        System.out.println("Feedback ID " + idExcluirFeedback + " excluído com sucesso.");
                                    } else {
                                        System.out.println("Feedback com ID " + idExcluirFeedback + " não encontrado ou não pertence a você.");
                                    }

                                } catch (Exception e) {
                                    System.out.println("Erro ao excluir feedback: " + e.getMessage());
                                }
                                break;

                            case 3: // Alterar Feedback
                                try {
                                    sc.nextLine(); // Limpar o buffer

                                    if (usuario == null) {
                                        System.out.println("Você precisa estar logado para alterar um feedback.");
                                        break;
                                    }

                                    System.out.print("Digite o ID do feedback que deseja alterar: ");
                                    int idAlterarFeedback = sc.nextInt();

                                    Feedback feedbackParaAlterar = null;

                                    for (Feedback feedback : Feedback.getFeedbacks()) {
                                        if (feedback.getIdFeedback() == idAlterarFeedback && feedback.getUsuario().equals(usuario)) {
                                            feedbackParaAlterar = feedback;
                                            break;
                                        }
                                    }

                                    if (feedbackParaAlterar == null) {
                                        System.out.println("Feedback com ID " + idAlterarFeedback + " não encontrado ou não pertence a você.");
                                        break;
                                    }

                                    sc.nextLine();
                                    System.out.print("Digite o novo comentário: ");
                                    String novoComentario = sc.nextLine();
                                    feedbackParaAlterar.setComentarioFeedback(novoComentario);

                                    System.out.print("Digite a nova URL da mídia (pressione Enter para manter a atual): ");
                                    String novaMidia = sc.nextLine();
                                    if (!novaMidia.isEmpty()) {
                                        feedbackParaAlterar.setMidiaFeedback(novaMidia);
                                    }

                                    System.out.println("Feedback ID " + idAlterarFeedback + " atualizado com sucesso!");

                                } catch (Exception e) {
                                    System.out.println("Erro ao alterar feedback: " + e.getMessage());
                                }
                                break;

                            case 4: // Checar informações de Feedback
                                try {
                                    sc.nextLine(); // Limpar o buffer

                                    if (usuario == null) {
                                        System.out.println("Você precisa estar logado para ver as informações do feedback.");
                                        break;
                                    }

                                    System.out.print("Digite o ID do feedback para ver os detalhes: ");
                                    int idDetalhesFeedback = sc.nextInt();

                                    Feedback feedbackSelecionado = null;

                                    for (Feedback feedback : Feedback.getFeedbacks()) {
                                        if (feedback.getIdFeedback() == idDetalhesFeedback) {
                                            feedbackSelecionado = feedback;
                                            break;
                                        }
                                    }

                                    if (feedbackSelecionado == null) {
                                        System.out.println("Feedback com ID " + idDetalhesFeedback + " não encontrado.");
                                        break;
                                    }

                                    System.out.println("\n---------- Detalhes do Feedback ----------");
                                    if (feedbackSelecionado.isAtivo()){
                                        System.out.println(feedbackSelecionado.getResumoFeedback());
                                    }
                                    System.out.println("------------------------------------------");

                                } catch (Exception e) {
                                    System.out.println("Erro ao obter detalhes do feedback: " + e.getMessage());
                                }
                                break;

                            case 5: // Dar up ou downvote a um Feedback
                                try {
                                    sc.nextLine(); // Limpar o buffer

                                    if (usuario == null) {
                                        System.out.println("Você precisa estar logado para votar em um feedback.");
                                        break;
                                    }

                                    System.out.print("Digite o ID do feedback que deseja votar: ");
                                    int idVotarFeedback = sc.nextInt();

                                    Feedback feedbackParaVotar = null;

                                    for (Feedback feedback : Feedback.getFeedbacks()) {
                                        if (feedback.getIdFeedback() == idVotarFeedback) {
                                            feedbackParaVotar = feedback;
                                            break;
                                        }
                                    }

                                    if (feedbackParaVotar == null) {
                                        System.out.println("Feedback com ID " + idVotarFeedback + " não encontrado.");
                                        break;
                                    }

                                    System.out.print("Digite 1 para upvote ou -1 para downvote: ");
                                    int voto = sc.nextInt();
                                    if (voto == 1) {
                                        feedbackParaVotar.setRatingFeedback(feedbackParaVotar.getRatingFeedback() + 1);
                                        System.out.println("Você deu um upvote ao feedback ID " + idVotarFeedback + ".");
                                    } else if (voto == -1) {
                                        feedbackParaVotar.setRatingFeedback(feedbackParaVotar.getRatingFeedback() - 1);
                                        System.out.println("Você deu um downvote ao feedback ID " + idVotarFeedback + ".");
                                    } else {
                                        System.out.println("Opção de voto inválida.");
                                    }

                                } catch (Exception e) {
                                    System.out.println("Erro ao votar no feedback: " + e.getMessage());
                                }
                                break;

                            case 6: // Adicionar mídia ao Feedback
                                try {
                                    sc.nextLine(); // Limpar o buffer

                                    if (usuario == null) {
                                        System.out.println("Você precisa estar logado para adicionar mídia a um feedback.");
                                        break;
                                    }

                                    System.out.print("Digite o ID do feedback que deseja adicionar mídia: ");
                                    int idAdicionarMidia = sc.nextInt();

                                    Feedback feedbackParaAdicionarMidia = null;

                                    for (Feedback feedback : Feedback.getFeedbacks()) {
                                        if (feedback.getIdFeedback() == idAdicionarMidia && feedback.getUsuario().equals(usuario)) {
                                            feedbackParaAdicionarMidia = feedback;
                                            break;
                                        }
                                    }

                                    if (feedbackParaAdicionarMidia == null) {
                                        System.out.println("Feedback com ID " + idAdicionarMidia + " não encontrado ou não pertence a você.");
                                        break;
                                    }

                                    sc.nextLine();
                                    System.out.print("Digite a URL da nova mídia: ");
                                    String novaMidia = sc.nextLine();
                                    feedbackParaAdicionarMidia.adicionarMidia(novaMidia);
                                    System.out.println("Mídia adicionada ao feedback ID " + idAdicionarMidia + " com sucesso!");

                                } catch (Exception e) {
                                    System.out.println("Erro ao adicionar mídia ao feedback: " + e.getMessage());
                                }
                                break;

                            case 7: // Remover mídia do Feedback
                                try {
                                    sc.nextLine(); // Limpar o buffer

                                    if (usuario == null) {
                                        System.out.println("Você precisa estar logado para remover mídia de um feedback.");
                                        break;
                                    }

                                    System.out.print("Digite o ID do feedback que deseja remover a mídia: ");
                                    int idRemoverMidia = sc.nextInt();

                                    Feedback feedbackParaRemoverMidia = null;

                                    for (Feedback feedback : Feedback.getFeedbacks()) {
                                        if (feedback.getIdFeedback() == idRemoverMidia && feedback.getUsuario().equals(usuario)) {
                                            feedbackParaRemoverMidia = feedback;
                                            break;
                                        }
                                    }

                                    if (feedbackParaRemoverMidia == null) {
                                        System.out.println("Feedback com ID " + idRemoverMidia + " não encontrado ou não pertence a você.");
                                        break;
                                    }

                                    feedbackParaRemoverMidia.excluirMidia();
                                    System.out.println("Mídia removida do feedback ID " + idRemoverMidia + " com sucesso!");

                                } catch (Exception e) {
                                    System.out.println("Erro ao remover mídia do feedback: " + e.getMessage());
                                }
                                break;

                            default:
                                System.out.println("Opção inválida!");
                                sc.nextLine();
                        }
                    } while (opcao != 0);
                    opcao = -1;
                    break;
            }

        } while (opcao != 0);
    }
}
