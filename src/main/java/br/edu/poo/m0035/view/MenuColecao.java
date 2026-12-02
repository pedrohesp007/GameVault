package br.edu.poo.m0035.view;

import br.edu.poo.m0035.dao.ColecaoDAO;
import br.edu.poo.m0035.model.Colecao;
import br.edu.poo.m0035.util.Entrada;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class MenuColecao {

    private final ColecaoDAO dao = new ColecaoDAO();

    public void iniciar() {

        int opcao;

        do {
            System.out.println("\n====================================");
            System.out.println("       GERENCIAR COLECOES");
            System.out.println("====================================");
            System.out.println("1 - Criar colecao");
            System.out.println("2 - Listar colecoes");
            System.out.println("3 - Atualizar colecao");
            System.out.println("4 - Excluir colecao");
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
                System.out.println("Erro no banco: " + e.getMessage());
            }

        } while (opcao != 0);
    }

    private void cadastrar() throws SQLException {

        Colecao colecao = new Colecao();

        colecao.setNome(Entrada.lerTexto("Nome: "));
        colecao.setDescricao(Entrada.lerTexto("Descricao: "));
        colecao.setDataCriacao(LocalDate.now());

        dao.inserir(colecao);

        System.out.println("Colecao cadastrada com sucesso!");
    }

    private void listar() throws SQLException {

        List<Colecao> colecoes = dao.listar();

        if (colecoes.isEmpty()) {
            System.out.println("Nenhuma colecao cadastrada!");
            return;
        }

        System.out.println("\n--- SUAS COLECOES ---");

        for (Colecao c : colecoes) {
            System.out.println("----------------------------");
            System.out.println("ID: " + c.getId());
            System.out.println("Nome: " + c.getNome());
            System.out.println("Descricao: " + c.getDescricao());
            System.out.println("Criada em: " + c.getDataCriacao());
        }
    }

    private void atualizar() throws SQLException {

        listar();

        int id = Entrada.lerInteiro("ID da colecao: ");

        Colecao colecao = dao.listar()
                .stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);

        if (colecao == null) {
            System.out.println("Colecao nao encontrada!");
            return;
        }

        colecao.setNome(Entrada.lerTexto("Novo nome: "));
        colecao.setDescricao(Entrada.lerTexto("Nova descricao: "));

        if (dao.atualizar(colecao)) {
            System.out.println("Colecao atualizada com sucesso!");
        }
    }

    private void excluir() throws SQLException {

        listar();

        int id = Entrada.lerInteiro("ID da colecao: ");

        String confirmacao = Entrada.lerTexto(
                "Confirma a exclusao? (S/N): "
        );

        if (!confirmacao.equalsIgnoreCase("S")) {
            System.out.println("Exclusao cancelada!");
            return;
        }

        try {
            if (dao.excluir(id)) {
                System.out.println("Colecao excluida com sucesso!");
            } else {
                System.out.println("Colecao nao encontrada!");
            }
        } catch (SQLException e) {
            if (e.getErrorCode() == 1451) {
                System.out.println(
                        "Nao e possivel excluir uma colecao que possui jogos!"
                );
            } else {
                throw e;
            }
        }
    }
}