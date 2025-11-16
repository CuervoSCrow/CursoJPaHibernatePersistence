package org.example.video_7_entidades_uno_a_uno;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.video_7_entidades_uno_a_uno.Entity.MismaId.SocioEntityMismaId;
import org.example.video_7_entidades_uno_a_uno.Entity.MismaId.TargetaSocioEntityMismaId;

import java.time.LocalDate;
import java.time.Month;
import java.util.HashMap;
import java.util.Map;

public class MainVideo7_4_MismaId {

    public static void main(String[] args) {
        Map<String,String> properties = new HashMap<>();
        properties.put("hibernate.sql_show","true");
        EntityManager em= null;
        EntityManagerFactory emf = null;
        try{
//            Creamos el EntityManagerFactory
            emf = Persistence.createEntityManagerFactory(
                    "lab-persistence-unit",
                    properties);
//            Creamos el EntityManager
            em = emf.createEntityManager();
//            Realiza las operaciones de Transaccion
            em.getTransaction().begin();

            SocioEntityMismaId socio = new SocioEntityMismaId(
                    "Pedro Fernandez",
                    "12345678",
                    LocalDate.of(1983, Month.NOVEMBER,18));

            TargetaSocioEntityMismaId targeta1 = new TargetaSocioEntityMismaId(
                    "ABCD-123-123-123",
                    socio);
            em.persist(socio);
            em.persist(targeta1);

            em.getTransaction().commit();
        }catch(Exception e){
            if(em!=null && em.getTransaction().isActive()){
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
