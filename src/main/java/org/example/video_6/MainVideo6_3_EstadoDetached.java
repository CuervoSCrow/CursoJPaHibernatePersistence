package org.example.video_6;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.video_6.model.Empleado;

import java.sql.SQLOutput;
import java.util.HashMap;
import java.util.Map;

public class MainVideo6_3_EstadoDetached {
    private static void estadoEntidad(Empleado empleado, EntityManager em){
        if(em.contains(empleado)){
            System.out.println("El empleado esta en el contexto de persistencia");
        }else{
            System.out.println("El empleado no esta en el estado de persistencia");
        }
    }

    public static void main(String[] args) {
        Map<String,String> properties = new HashMap<>();
        properties.put("hibernate.show_sql","true");
        EntityManager em = null;
        EntityManagerFactory emf = null;

        try{
//            Crea el EntityManagerFactory
            emf = Persistence.createEntityManagerFactory(
                    "lab-persistence-unit",
                    properties);

//            Crea el Entity Manager
            em = emf.createEntityManager();

            System.out.println("\n==== Iniciando la transaccion ====");
            em.getTransaction().begin();

            Empleado empleado =em.find(Empleado.class,1);
            estadoEntidad(empleado,em);

//            Estado Detached Forma 1
//            em.detach(empleado);
//            estadoEntidad(empleado,em);
            em.getTransaction().commit();
//            Estado Detached Forma 2
            em.close();
            em= emf.createEntityManager();
            estadoEntidad(empleado,em);
            em.getTransaction().begin();

            empleado.setNombres("Angel Pascal");
            em.merge(empleado);
            estadoEntidad(empleado,em);

            em.getTransaction().commit();


        }catch (Exception e) {
            if (em != null && em.getTransaction().isActive()) {
                em.getTransaction().rollback();
                System.out.println("==== Transaccion revertida por error ====");
            }
            e.printStackTrace();
        } finally {
//            Cerrar los recursos adecuadamente
            if (em != null && em.isOpen()) {
                em.close();
            }
            if (emf != null && emf.isOpen()) {
                emf.close();
            }
        }
    }
}
