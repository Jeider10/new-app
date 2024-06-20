package com.ejemplo.pruebajpa;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.List;

public class App {

    private static final Logger logger = LogManager.getLogger(App.class);

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("JpaClientViewerServices");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            // Crear un nuevo cliente
            Cliente nuevoCliente = new Cliente();
            nuevoCliente.setNombre("Juan Perez");
            nuevoCliente.setEmail("juan.perez@example.com");
            em.persist(nuevoCliente);

            em.getTransaction().commit();
            logger.info("Cliente guardado con éxito");

            // Consultar todos los clientes
            List<Cliente> clientes = em.createQuery("SELECT c FROM Cliente c", Cliente.class).getResultList();
            for (Cliente cliente : clientes) {
                logger.info("Cliente: " + cliente.getNombre() + ", Email: " + cliente.getEmail());
            }
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            logger.error("Error al interactuar con la base de datos", e);
        } finally {
            em.close();
            emf.close();
        }
    }
}