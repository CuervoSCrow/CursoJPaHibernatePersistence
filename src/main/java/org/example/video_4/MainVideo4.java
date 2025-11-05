package org.example.video_4;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.video_4.model.Direccion;
import org.example.video_4.model.Empleado;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Month;
import java.util.HashMap;
import java.util.Map;

public class MainVideo4 {
    public static void main(String[] args) {
        Map<String,String> properties = new HashMap<>();
        properties.put("hibernate.show_sql","true");
        EntityManager em= null;
        EntityManagerFactory emf = null;
        try{
//            Crea Entity Manager Factory
            emf = Persistence.createEntityManagerFactory(
                    "lab-persistence-unit",
                    properties);
//            Crea el Entity Manager
            em = emf.createEntityManager();

//            Realiza las operaciones de transaccion
            System.out.println("\n==== Iniciando la transaccion ====");
//            Iniciando la transaccion
            em.getTransaction().begin();
            Empleado empleado1 = new Empleado(
                    "Pedro Perez",
                    "12345678",
                    "7351404939",
                    LocalDate.of(1983, Month.MARCH,10),
                    0,
                    1,
                    new BigDecimal(1250.45));
            em.persist(empleado1);
            Empleado empleado2 = new Empleado(
                    "Juan Castillo",
                    "12345679",
                    "7353709847",
                    LocalDate.of(1987,Month.JUNE,24),
                    0,
                    1,
                    new BigDecimal(1350.45));
            em.persist(empleado2);
            Direccion direccion1 = new Direccion(
                "calle 10",
                "Madrid",
                "Espana"
            );
            em.persist(direccion1);
            em.getTransaction().commit();
        }catch(Exception e){
            if(em!=null && em.getTransaction().isActive()){
                em.getTransaction().rollback();
                System.out.println("==== Transaccion revertida por error ====");
            }
            e.printStackTrace();
        }finally {
//            Crerrar los recursos correctamente
            if(em!=null && em.isOpen()){
                em.close();
            }
            if(emf != null && emf.isOpen()){
                emf.close();
            }
        }
    }
}
