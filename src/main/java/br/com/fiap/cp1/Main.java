package br.com.fiap.cp1;

import br.com.fiap.cp1.model.Funcionario;
import br.com.fiap.cp1.model.FuncionarioEstagiario;
import br.com.fiap.cp1.model.FuncionarioGerente;
import br.com.fiap.cp1.model.FuncionarioSenior;
import br.com.fiap.cp1.repository.FuncionarioRepository;
import br.com.fiap.cp1.util.JPAUtil;
import br.com.fiap.cp1.util.TabelaFuncionario;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║   2TDSR - CP1 - Java Advanced                ║");
        System.out.println("║   Aluno: Felipe Ishii | RM: 565339           ║");
        System.out.println("║   Aluno: Gabriel Maciel | RM: 562795         ║");
        System.out.println("║   Aluno: Matheus Molina | RM: 563399         ║");
        System.out.println("║   Aluno: Thomas Fontes | RM: 562254          ║");
        System.out.println("║   Aluno: Vitória Rodrigues | RM: 565160      ║");
        System.out.println("╚══════════════════════════════════════════════╝\n");


        System.out.println("══════════════════════════════════════");
        System.out.println(" PARTE 1 - HIERARQUIA DE CLASSES");
        System.out.println("══════════════════════════════════════\n");

        // Funcionário comum: 160h × R$25/h = R$4.000
        Funcionario func1 = new Funcionario("Carlos Silva", 160, 25.00);
        func1.imprimirInformacao();

        // Funcionário Sênior: 160h × R$40/h + (160/15 = 10 bônus × R$200) = R$8.400
        FuncionarioSenior senior = new FuncionarioSenior("Ana Oliveira", 160, 40.00, 200.00);
        senior.imprimirInformacao();

        // Estagiário: 80h × R$15/h + R$300 transporte = R$1.500
        FuncionarioEstagiario estagiario = new FuncionarioEstagiario(
                "Pedro Costa", 80, 15.00, 300.00, "Análise e Desenvolvimento de Sistemas");
        estagiario.imprimirInformacao();

        // Gerente: 176h × R$60/h + R$3.000 lucros + R$1.500 cargo = R$15.060
        FuncionarioGerente gerente = new FuncionarioGerente(
                "Mariana Souza", 176, 60.00, 3000.00, 1500.00);
        gerente.imprimirInformacao();

        System.out.println("\n══════════════════════════════════════");
        System.out.println(" PARTE 2 - SQL VIA REFLECTION");
        System.out.println("══════════════════════════════════════\n");

        TabelaFuncionario tabela = new TabelaFuncionario();


        tabela.gerarCreateTableSQL(Funcionario.class);

        System.out.println();

        tabela.gerarSelectSQL(func1);
        tabela.gerarSelectSQL(senior);

        System.out.println();


        tabela.gerarInsertSQL(senior);

        System.out.println();


        tabela.gerarUpdateSQL(senior, 1L);

        System.out.println();

        tabela.gerarDeleteSQL(gerente, 2L);

        System.out.println("\n══════════════════════════════════════");
        System.out.println(" PARTE 3 - CRUD COM JPA + ORACLE");
        System.out.println("══════════════════════════════════════\n");

        FuncionarioRepository repo = new FuncionarioRepository();


        System.out.println("--- CREATE (INSERT) ---");
        Funcionario novoFunc = new Funcionario("Gabriel Maciel", 160, 30.00);
        repo.salvar(novoFunc);
        Long idSalvo = novoFunc.getId();

        FuncionarioSenior novoSenior = new FuncionarioSenior("Lúcia Ferreira", 120, 50.00, 250.00);
        repo.salvar(novoSenior);

        FuncionarioEstagiario novoEstagiario = new FuncionarioEstagiario(
                "João Pereira", 60, 12.00, 250.00, "Ciência da Computação");
        repo.salvar(novoEstagiario);

        FuncionarioGerente novoGerente = new FuncionarioGerente(
                "Fernanda Lima", 180, 70.00, 4000.00, 2000.00);
        repo.salvar(novoGerente);


        System.out.println("\n--- READ (SELECT por ID) ---");
        Funcionario encontrado = repo.buscarPorId(idSalvo);
        if (encontrado != null) encontrado.imprimirInformacao();


        System.out.println("\n--- READ (SELECT todos) ---");
        List<Funcionario> todos = repo.listarTodos();
        todos.forEach(f -> System.out.println("  → " + f));


        System.out.println("\n--- UPDATE ---");
        if (encontrado != null) {
            encontrado.setNome("Gabriel Maciel (Atualizado)");
            encontrado.setValorHora(35.00);
            repo.atualizar(encontrado);
        }


        Funcionario atualizado = repo.buscarPorId(idSalvo);
        if (atualizado != null) atualizado.imprimirInformacao();


        System.out.println("\n--- DELETE ---");
        repo.deletar(idSalvo);


        Funcionario removido = repo.buscarPorId(idSalvo);
        System.out.println("Após DELETE, funcionário ainda existe? " + (removido != null));

        System.out.println("\n--- Lista final após DELETE ---");
        List<Funcionario> listaFinal = repo.listarTodos();
        listaFinal.forEach(f -> System.out.println("  → " + f));


        JPAUtil.close();

        System.out.println("\n╔══════════════════════════════════════════════╗");
        System.out.println("║   Programa encerrado com sucesso!            ║");
        System.out.println("╚══════════════════════════════════════════════╝");
    }
}
