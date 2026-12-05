package br.edu.poo.m0035.view;

import br.edu.poo.m0035.dao.ColecaoDAO;
import br.edu.poo.m0035.dao.JogoDAO;
import br.edu.poo.m0035.model.Colecao;
import br.edu.poo.m0035.model.Jogo;
import br.edu.poo.m0035.util.Entrada;

import java.sql.SQLException;
import java.util.List;
import java.util.Locale;

public class MenuJogo {

    private final JogoDAO jogoDAO = new JogoDAO();
    private final ColecaoDAO colecaoDAO = new ColecaoDAO();

    public void iniciar() {

        int opcao;

        do {

            System.out.println("\n====================================");
            System.out.println("       MINHA BIBLIOTECA - NEXTLEVEL");
            System.out.println("====================================");
            System.out.println("1 - Cadastrar jogo");
            System.out.println("2 - Listar jogos");
            System.out.println("3 - Atualizar jogo");
            System.out.println("4 - Excluir jogo");
            System.out.println("5 - Pesquisar e filtrar jogos");
            System.out.println("0 - Voltar");
            System.out.println("====================================");

            opcao = Entrada.lerInteiro("Escolha uma opcao: ");

            try {

                switch (opcao) {
                    case 1 -> cadastrar();
                    case 2 -> listar();
                    case 3 -> atualizar();
                    case 4 -> excluir();
                    case 5 -> filtrar();
                    case 0 -> System.out.println("Voltando...");
                    default -> System.out.println("Opcao invalida!");
                }

            } catch (SQLException e) {
                System.out.println("Erro: " + e.getMessage());
            }

        } while (opcao != 0);
    }

    private void cadastrar() throws SQLException {

        Colecao colecao = escolherColecao();

        if (colecao == null) {
            return;
        }

        Jogo jogo = new Jogo();

        preencherDados(jogo);
        jogo.setColecao(colecao);

        jogoDAO.inserir(jogo);

        System.out.println("Jogo cadastrado com sucesso!");
    }

    private void listar() throws SQLException {

        List<Jogo> jogos = jogoDAO.listar();

        if (jogos.isEmpty()) {
            System.out.println("Nenhum jogo cadastrado!");
            return;
        }

        System.out.println("\n--- SEUS JOGOS ---");

        exibirJogos(jogos);
    }

    private void exibirJogos(List<Jogo> jogos) {

        for (Jogo jogo : jogos) {

            System.out.println("----------------------------");
            System.out.println("ID: " + jogo.getId());
            System.out.println("Titulo: " + jogo.getTitulo());
            System.out.println("Genero: " + jogo.getGenero());
            System.out.println("Plataforma: " + jogo.getPlataforma());
            System.out.println("Nota: " + jogo.getNota());
            System.out.println("Horas jogadas: " + jogo.getHorasJogadas());
            System.out.println("Status: " + jogo.getStatus());
            System.out.println("Colecao: " + jogo.getColecao().getNome());
        }

        System.out.println("----------------------------");
        System.out.println("Total de jogos: " + jogos.size());
    }

    private void filtrar() throws SQLException {

        int opcao;

        do {

            System.out.println("\n====================================");
            System.out.println("         FILTRAR BIBLIOTECA");
            System.out.println("====================================");
            System.out.println("1 - Pesquisar por titulo");
            System.out.println("2 - Filtrar por genero");
            System.out.println("3 - Filtrar por plataforma");
            System.out.println("4 - Filtrar por status");
            System.out.println("5 - Filtrar por colecao");
            System.out.println("0 - Voltar");
            System.out.println("====================================");

            opcao = Entrada.lerInteiro("Escolha uma opcao: ");

            if (opcao == 0) {
                return;
            }

            List<Jogo> jogos = jogoDAO.listar();
            List<Jogo> resultado;

            switch (opcao) {

                case 1 -> {

                    String titulo = Entrada.lerTexto("Titulo: ");

                    resultado = jogos.stream()
                            .filter(j -> corresponde(j.getTitulo(), titulo))
                            .toList();
                }

                case 2 -> {

                    String genero = Entrada.lerTexto("Genero: ");

                    resultado = jogos.stream()
                            .filter(j -> corresponde(j.getGenero(), genero))
                            .toList();
                }

                case 3 -> {

                    String plataforma = Entrada.lerTexto("Plataforma: ");

                    resultado = jogos.stream()
                            .filter(j -> corresponde(j.getPlataforma(), plataforma))
                            .toList();
                }

                case 4 -> {

                    String status = escolherStatus();

                    resultado = jogos.stream()
                            .filter(j -> status.equalsIgnoreCase(j.getStatus()))
                            .toList();
                }

                case 5 -> {

                    Colecao colecao = escolherColecao();

                    if (colecao == null) {
                        continue;
                    }

                    resultado = jogos.stream()
                            .filter(j -> j.getColecao().getId() == colecao.getId())
                            .toList();
                }

                default -> {
                    System.out.println("Opcao invalida!");
                    continue;
                }
            }

            if (resultado.isEmpty()) {

                System.out.println("Nenhum jogo encontrado!");

            } else {

                System.out.println("\n--- RESULTADO DA PESQUISA ---");

                exibirJogos(resultado);
            }

        } while (opcao != 0);
    }

    private boolean corresponde(String valor, String pesquisa) {

        return valor != null
                && !pesquisa.isBlank()
                && valor.toLowerCase(Locale.ROOT)
                .contains(pesquisa.trim().toLowerCase(Locale.ROOT));
    }

    private void atualizar() throws SQLException {

        listar();

        int id = Entrada.lerInteiro("ID do jogo para atualizar: ");

        Jogo jogo = jogoDAO.listar()
                .stream()
                .filter(j -> j.getId() == id)
                .findFirst()
                .orElse(null);

        if (jogo == null) {
            System.out.println("Jogo nao encontrado!");
            return;
        }

        Colecao colecao = escolherColecao();

        if (colecao == null) {
            return;
        }

        preencherDados(jogo);
        jogo.setColecao(colecao);

        if (jogoDAO.atualizar(jogo)) {

            System.out.println("Jogo atualizado com sucesso!");

        } else {

            System.out.println("Nao foi possivel atualizar!");
        }
    }

    private void excluir() throws SQLException {

        listar();

        int id = Entrada.lerInteiro("ID do jogo para excluir: ");

        String confirmacao = Entrada.lerTexto(
                "Confirma a exclusao? (S/N): "
        );

        if (!confirmacao.equalsIgnoreCase("S")) {

            System.out.println("Exclusao cancelada!");
            return;
        }

        if (jogoDAO.excluir(id)) {

            System.out.println("Jogo excluido com sucesso!");

        } else {

            System.out.println("Jogo nao encontrado!");
        }
    }

    private Colecao escolherColecao() throws SQLException {

        List<Colecao> colecoes = colecaoDAO.listar();

        if (colecoes.isEmpty()) {

            System.out.println("Cadastre uma colecao primeiro!");
            return null;
        }

        System.out.println("\n--- COLECOES DISPONIVEIS ---");

        for (Colecao colecao : colecoes) {

            System.out.println(
                    colecao.getId() + " - " + colecao.getNome()
            );
        }

        int id = Entrada.lerInteiro("Escolha o ID da colecao: ");

        for (Colecao colecao : colecoes) {

            if (colecao.getId() == id) {
                return colecao;
            }
        }

        System.out.println("Colecao nao encontrada!");

        return null;
    }

    private void preencherDados(Jogo jogo) {

        jogo.setTitulo(Entrada.lerTexto("Titulo: "));
        jogo.setGenero(Entrada.lerTexto("Genero: "));
        jogo.setPlataforma(Entrada.lerTexto("Plataforma: "));

        jogo.setNota(
                Entrada.lerDouble("Nota (0 a 10): ", 0, 10)
        );

        jogo.setHorasJogadas(
                Entrada.lerDouble("Horas jogadas: ", 0, 99999999)
        );

        jogo.setStatus(escolherStatus());
    }

    private String escolherStatus() {

        while (true) {

            System.out.println("\n--- STATUS DO JOGO ---");
            System.out.println("1 - Jogando");
            System.out.println("2 - Zerado");
            System.out.println("3 - Abandonado");
            System.out.println("4 - Desejado");

            int opcao = Entrada.lerInteiro("Escolha o status: ");

            switch (opcao) {

                case 1:
                    return "JOGANDO";

                case 2:
                    return "ZERADO";

                case 3:
                    return "ABANDONADO";

                case 4:
                    return "DESEJADO";

                default:
                    System.out.println("Status invalido!");
            }
        }
    }

    public void importarJogo(String titulo, String genero,
                             String plataforma) throws SQLException {

        Colecao colecao = escolherColecao();

        if (colecao == null) {
            return;
        }

        Jogo jogo = new Jogo();

        jogo.setTitulo(titulo);
        jogo.setGenero(genero);
        jogo.setPlataforma(plataforma);
        jogo.setColecao(colecao);

        System.out.println("\n--- IMPORTAR JOGO ---");
        System.out.println("Titulo: " + titulo);
        System.out.println("Genero: " + genero);
        System.out.println("Plataforma: " + plataforma);

        jogo.setNota(
                Entrada.lerDouble("Nota pessoal (0 a 10): ", 0, 10)
        );

        jogo.setHorasJogadas(
                Entrada.lerDouble("Horas jogadas: ", 0, 99999999)
        );

        jogo.setStatus(escolherStatus());

        jogoDAO.inserir(jogo);

        System.out.println("Jogo importado com sucesso!");
    }
}