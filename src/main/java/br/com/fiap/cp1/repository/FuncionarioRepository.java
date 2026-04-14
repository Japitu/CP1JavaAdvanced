package br.com.fiap.cp1.repository;

import br.com.fiap.cp1.model.Funcionario;
import br.com.fiap.cp1.util.JPAUtil;
import br.com.fiap.cp1.util.TabelaFuncionario;
import jakarta.persistence.EntityManager;

import java.util.List;

public class FuncionarioRepository {

    private final TabelaFuncionario tabela = new TabelaFuncionario();



    public void salvar(Funcionario funcionario) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            System.out.println("\n[CRUD - CREATE]");
            tabela.gerarInsertSQL(funcionario);

            em.persist(funcionario);

            em.getTransaction().commit();
            System.out.println("[JPA] Funcionário salvo com ID: " + funcionario.getId());
        } catch (Exception e) {
            em.getTransaction().rollback();
            System.err.println("[JPA] Erro ao salvar: " + e.getMessage());
        } finally {
            em.close();
        }
    }


    public Funcionario buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            System.out.println("\n[CRUD - READ por ID]");
            System.out.println("[SQL] SELECT * FROM T_FUNCIONARIO WHERE ID_FUNCIONARIO = " + id + ";");

            Funcionario f = em.find(Funcionario.class, id);
            if (f != null) {
                System.out.println("[JPA] Funcionário encontrado: " + f);
            } else {
                System.out.println("[JPA] Funcionário com ID " + id + " não encontrado.");
            }
            return f;
        } finally {
            em.close();
        }
    }


    public List<Funcionario> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            System.out.println("\n[CRUD - READ todos]");
            System.out.println("[SQL] SELECT * FROM T_FUNCIONARIO;");

            List<Funcionario> lista = em
                .createQuery("SELECT f FROM Funcionario f", Funcionario.class)
                .getResultList();

            System.out.println("[JPA] Total de funcionários encontrados: " + lista.size());
            return lista;
        } finally {
            em.close();
        }
    }


    public void atualizar(Funcionario funcionario) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();

            System.out.println("\n[CRUD - UPDATE]");
            tabela.gerarUpdateSQL(funcionario, funcionario.getId());

            em.merge(funcionario);
            em.getTransaction().commit();
            System.out.println("[JPA] Funcionário atualizado com sucesso.");
        } catch (Exception e) {
            em.getTransaction().rollback();
            System.err.println("[JPA] Erro ao atualizar: " + e.getMessage());
        } finally {
            em.close();
        }
    }


    public void deletar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();

            Funcionario funcionario = em.find(Funcionario.class, id);
            if (funcionario != null) {
                System.out.println("\n[CRUD - DELETE]");
                tabela.gerarDeleteSQL(funcionario, id);

                em.remove(funcionario); // equivale a DELETE FROM T_FUNCIONARIO WHERE ID = ?

                em.getTransaction().commit();
                System.out.println("[JPA] Funcionário com ID " + id + " removido com sucesso.");
            } else {
                em.getTransaction().rollback();
                System.out.println("[JPA] Funcionário com ID " + id + " não encontrado para exclusão.");
            }
        } catch (Exception e) {
            em.getTransaction().rollback();
            System.err.println("[JPA] Erro ao deletar: " + e.getMessage());
        } finally {
            em.close();
        }
    }
}
