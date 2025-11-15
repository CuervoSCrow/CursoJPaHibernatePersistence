package org.example.video_6;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.video_6.model.Empleado;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Month;
import java.util.HashMap;
import java.util.Map;

public class MainVideo6_1_EstadoNew {
    private static void estadoEntidad(Empleado empleado, EntityManager em){
        if(em.contains(empleado)){
            System.out.println("El empleado esta en el contexto de persistencia ");
        }else{
            System.out.println("El empleado NO esta en el contexto de persisteniia");
        }

    }
    public static void main(String[] args) {
        Map<String , String > properties = new HashMap<>();
        properties.put("hibernate.show_sql","true");
        EntityManager em = null;
        EntityManagerFactory emf = null;
        try{
//            Crea el EntityManagerFactory
            emf= Persistence.createEntityManagerFactory(
                    "lab-persistence-unit",
                    properties);
//            Crea el EntityManager
            em = emf.createEntityManager();
//            Realiza las Operaciones de Transaccion
            System.out.println("\n==== Iniciando la transaccion ====");

            em.getTransaction().begin();
//            Estado New =========================================================
            Empleado empleado = new Empleado(
                    "Pedro Perez",
                    "12345678",
                    "7353709847",
                    LocalDate.of(1983, Month.NOVEMBER,18),
                    0,
                    (short)1,
                    new BigDecimal("1250.45"));

            estadoEntidad(empleado,em);
            em.persist(empleado);
            estadoEntidad(empleado,em);

            em.getTransaction().commit();

        }catch(Exception e){
            if(em!=null &&em.getTransaction().isActive()){
                em.getTransaction().rollback();
                System.out.println("==== Transaccion revertida por error ====");
            }
            e.printStackTrace();
        }finally {
//            Cerrar los recursos adecuadamente
            if(em!=null && em.isOpen()){
                em.close();
            }
            if(emf!=null && emf.isOpen()){
                emf.close();
            }
        }
    }
}
