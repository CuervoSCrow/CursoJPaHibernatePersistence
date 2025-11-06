package org.example.video_5;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.video_5.model.Direccion;
import org.example.video_5.model.Empleado;
import org.example.video_5.model.LineaFactura1;
import org.example.video_5.model.LineaFactura2;
import org.example.video_5.model.pkey.LineaFacturaPK;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Month;
import java.util.HashMap;
import java.util.Map;

public class MainVideo5 {
    public static void main(String[] args) {
        Map<String,String> properties = new HashMap<>();
        properties.put("hibernate.show_sql","true");
        EntityManager em = null;
        EntityManagerFactory emf = null;
        try{
//            Crea el entity Manager Factory
            emf = Persistence.createEntityManagerFactory(
                    "lab-persistence-unit",
                    properties);
//             Crea Entity Manager
            em = emf.createEntityManager();
//            Realiza las operaciones de transaccion
            System.out.println("\n==== Iniciando la transaccion ====");
//            Iniciando la transaccion
            em.getTransaction().begin();
            Empleado empleado1 = new Empleado(
                    "Pedro Perez",
                    "12345678",
                    "7351404939",
                    LocalDate.of(1983, Month.NOVEMBER,18),
                    0,
                    1,
                    new BigDecimal(1250.45));
            em.persist(empleado1);
            Empleado empleado2= new Empleado(
                    "Juan Castillo",
                    "12345679",
                    "7353709847",
                    LocalDate.of(1987,Month.JUNE,24),
                    0,
                    1,
                    new BigDecimal(1350.45));
            em.persist(empleado2);
            Direccion direccion1= new Direccion(
                    "calle 10",
                    "Madrid",
                    "Espania");
            em.persist(direccion1);

            LineaFacturaPK lfPK = new LineaFacturaPK(
                    "F00452534",
                    45);

            LineaFactura1 lf1 = new LineaFactura1(
                    lfPK,5,
                    new BigDecimal(13.45),
                    21,
                    0);
            em.persist(lf1);

            LineaFactura2 lf2 = new LineaFactura2(
                    "F00452534",
                    45,
                    4,
                    new BigDecimal(16.14),
                    21,
                    0);
            em.persist(lf2);

            em.getTransaction().commit();
        }catch(Exception e){
            if(em!=null && em.getTransaction().isActive()){
                em.getTransaction().rollback();
                System.out.println("==== Transaccion revertida por error");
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
