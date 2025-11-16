package org.example.video_7_entidades_uno_a_uno;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.video_7_entidades_uno_a_uno.Entity.Bidireccional.SocioEntityBidi;
import org.example.video_7_entidades_uno_a_uno.Entity.Bidireccional.TargetaSocioEntityBidi;

import java.time.LocalDate;
import java.time.Month;
import java.util.HashMap;
import java.util.Map;

public class MainVideo7_3_Bidireccional {
    public static void main(String[] args) {
        Map<String,String> properties = new HashMap<>();
        properties.put("hibernate.sql_show","true");
        EntityManager em = null;
        EntityManagerFactory emf = null;
        try{
//            Creamos el EntityManagerFactory
            emf = Persistence.createEntityManagerFactory(
                    "lab-persistence-unit",
                    properties);
//            creamos el EntityManager
            em = emf.createEntityManager();

//          Realiza las operaciones de transaccion
            em.getTransaction().begin();

//            A nivel de base de datos no se nota la diferencia ya qu ela bd es unidireccional
//            pero cuando buscamos los campos en un find la base trae al socio que no muestra
//            el toString ya que la primera vez que se invoca nos da null
            SocioEntityBidi socio1 = new SocioEntityBidi(
                    "Pedro Perez",
                    "12345678",
                    LocalDate.of(2000, Month.NOVEMBER,18));
            TargetaSocioEntityBidi targeta1 = new TargetaSocioEntityBidi(
                    "ABCD-111-222-333",
                    socio1);

            em.persist(socio1);
            em.persist(targeta1);

            em.getTransaction().commit();
            System.out.println("Socio1: "+socio1.toString());//Primera vez que invocamos a toString
            em.getTransaction().begin();

            em.clear();
            socio1=null;
            SocioEntityBidi socio2 = em.find(SocioEntityBidi.class,1);
            System.out.println("Socio2: "+socio2.toString()); //Segunda invocacion del toString

            em.getTransaction().commit();

        }catch(Exception e){
            if(em!=null && em.getTransaction().isActive()){
                em.getTransaction().rollback();
                System.out.println("==== Transaccion revertida por error ====");
            }
            e.printStackTrace();
        }finally {
//            cerrar los recursos adecuadamente
            if(em!=null && em.isOpen()){
                em.close();
            }
            if(emf != null && emf.isOpen()){
                emf.close();
            }
        }
    }
}
