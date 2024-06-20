package com.cloud.openjpa.model;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;
import java.util.List;

public class App {

    private static final Logger logger = LogManager.getLogger(App.class);

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("my-persistence-unit");
        EntityManager em = emf.createEntityManager();

        // Crear una entidad Cliente
        em.getTransaction().begin();
        Cliente cliente = new Cliente();
        cliente.setNombre("Juan Perez");
        cliente.setEmail("juan.perez@example.com");
        em.persist(cliente);
        em.getTransaction().commit();

        // Consultar entidades Cliente
        TypedQuery<Cliente> query = em.createQuery("SELECT * FROM pruebajpa.cliente c", Cliente.class);
        List<Cliente> clientes = query.getResultList();
        for (Cliente c : clientes) {
            logger.info("Cliente: " + c.getNombre() + ", Email: " + c.getEmail());
        }

        em.close();
        emf.close();
    }
}