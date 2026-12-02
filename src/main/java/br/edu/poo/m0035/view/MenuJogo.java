package br.edu.poo.m0035.view;

import br.edu.poo.m0035.dao.ColecaoDAO;
import br.edu.poo.m0035.dao.JogoDAO;
import br.edu.poo.m0035.model.Colecao;
import br.edu.poo.m0035.model.Jogo;
import br.edu.poo.m0035.util.Entrada;

import java.sql.SQLException;
import java.util.List;

public class MenuJogo {

    private final JogoDAO jogoDAO = new JogoDAO();
    private final ColecaoDAO colecaoDAO = new ColecaoDAO();

    public void iniciar() {
        int opcao;

        do {
            System.out.println("\n====================================");
            System.out.println("         GERENCIAR JOGOS");
            System.out.println("====================================");
            System.out.println("1 - Cadastrar jogo");
            System.out.println("2 - Listar jogos");
            System.out.println("3 - Atualizar jogo");
            System.out.println("4 - Excluir jogo");
            System.out.println("0 - Voltar");
            System.out.println("====================================");

            opcao = Entrada.lerInteiro("Escolha uma opcao: ");

            try {
                switch (opcao) {
                    case 1 -> cadastrar();
                    case 2 -> listar();
                    case 3 -> atualizar();
                    case 4 -> excluir();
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