package org.example.video_3;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.video_3.model.Empleado;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Month;
import java.util.HashMap;
import java.util.Map;

public class MainVideo3 {
    public static void main(String[] args) {
        Map<String, String> properties = new HashMap<>();
        properties.put("hibernate.show_sql", "true");
        EntityManager em = null;
        EntityManagerFactory emf = null;
        try {
//            Crea EntityManagerFactory
            emf = Persistence.createEntityManagerFactory(
                    "lab-persistence-unit",
                    properties);
//            Crea el EntityManager
            em = emf.createEntityManager();

//            Realiza las operaciones de transaccion
            System.out.println("\n==== Iniciando la transaccion ====");
//            Iniciando transaccion
            em.getTransaction().begin();

            Empleado empleado = new Empleado(1,
                    "Pedro Perez",
                    "12345678",
                    "7351404939",
                    LocalDate.of(1983, Month.MARCH,10),
                    0,
                    1,
                    new BigDecimal(1250.45));
            em.persist(empleado);

            em.getTransaction().commit();
            em.getTransaction().begin();
            em.detach(empleado);
            empleado = em.find(Empleado.class,1);
//            System.out.println("Edad: "+empleado.calcularEdad());
            System.out.println("Edad: "+empleado.getEdad());
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em != null && em.getTransaction().isActive()) {
                em.getTransaction().rollback();
                System.out.println("=== Transaccion Revertida por error ===");
            }
            e.printStackTrace();
        } finally {
//            Cerrar los recursos correctamente
            if (em != null && em.isOpen()) {
                em.close();
            }
            if (emf != null && emf.isOpen()) {
                emf.close();
            }
        }
    }
}
