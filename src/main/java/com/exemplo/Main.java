package com.exemplo;

import com.exemplo.model.Produto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("produtoPU");
        EntityManager em = emf.createEntityManager();

        try {
            // Inicia transação
            em.getTransaction().begin();

            // Cria produtos de exemplo
            Produto produto1 = new Produto("Notebook", 3500.00, 10);
            Produto produto2 = new Produto("Mouse", 45.90, 50);
            Produto produto3 = new Produto("Teclado", 120.00, 30);

            // Persiste os produtos
            em.persist(produto1);
            em.persist(produto2);
            em.persist(produto3);

            // Commit da transação
            em.getTransaction().commit();

            System.out.println("\n=== PRODUTOS SALVOS COM SUCESSO ===");
            System.out.println(produto1);
            System.out.println(produto2);
            System.out.println(produto3);

            // Busca todos os produtos
            System.out.println("\n=== BUSCANDO TODOS OS PRODUTOS ===");
            var produtos = em.createQuery("FROM Produto", Produto.class).getResultList();
            produtos.forEach(System.out::println);

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
}
