package org.example.video_7_entidades_uno_a_uno;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.video_7_entidades_uno_a_uno.Entity.Unidireccional1_2.SocioEntity_2;
import org.example.video_7_entidades_uno_a_uno.Entity.Unidireccional1_2.TargetaSocioEntity_2;

import java.time.LocalDate;
import java.time.Month;
import java.util.HashMap;
import java.util.Map;

public class MainVideo7_2_Unidireccional {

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
//            Crea el EntityManager
            em = emf.createEntityManager();

//            Realiza las operaciones de Transaccion
            em.getTransaction().begin();

//             Parte 2 Unidireccional
//            En esta parte 2 direccional puede haber varios socios sin targetas
//            Pero no varias tergetas sin socio.
            SocioEntity_2 socio = new SocioEntity_2(
                    "Ulises Vidal",
                    "12345678",
                    LocalDate.of(2000, Month.APRIL,20));

            TargetaSocioEntity_2 targeta1 = new TargetaSocioEntity_2(
                    "ABCD-111-222-333",
                    socio);
            em.persist(socio);
            em.persist(targeta1);

            SocioEntity_2 socio2 = new SocioEntity_2(
                    "Luis Garcia",
                    "12345679",
                    LocalDate.of(2001,Month.JUNE,24));
            em.persist(socio2);

            em.getTransaction().commit();

        }catch(Exception e){
            if(em!=null &&em.getTransaction().isActive()){
                em.getTransaction().rollback();
                System.out.println("==== Transaccion revertida por error ====");
            }
            e.printStackTrace();
        }finally {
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
