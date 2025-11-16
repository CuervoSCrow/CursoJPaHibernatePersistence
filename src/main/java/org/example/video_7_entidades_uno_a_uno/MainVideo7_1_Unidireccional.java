package org.example.video_7_entidades_uno_a_uno;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.video_7_entidades_uno_a_uno.Entity.Unidireccional.SocioEntity;
import org.example.video_7_entidades_uno_a_uno.Entity.Unidireccional.TargetaSocioEntity;

import java.time.LocalDate;
import java.time.Month;
import java.util.HashMap;
import java.util.Map;

public class MainVideo7_1_Unidireccional {
    public static void main(String[] args) {
        Map<String,String> properties = new HashMap<>();
        EntityManager em = null;
        EntityManagerFactory emf = null;
        try{
//            Crea EntityManager Factory
            emf = Persistence.createEntityManagerFactory(
                    "lab-persistence-unit",
                    properties);
//            Crea el EntityManager
            em = emf.createEntityManager();
//            Realiza las Operaciones de transaccion
            System.out.println("\n==== Iniciando la Transaccion ====");
            em.getTransaction().begin();

//            Parte 1 .- Unidireccional
            TargetaSocioEntity targeta1 = new TargetaSocioEntity("ABCD-111-222-333");
            SocioEntity socio1 = new SocioEntity("Pedro Paez","12345678",
                    LocalDate.of(2000, Month.APRIL,15),targeta1);

            em.persist(targeta1);
            em.persist(socio1);

//            Creamos 2 socios que tengan la misma tarjeta y genera un error ya que no se puede
//            tener 2 socios con 1 misma targeta este ejemplo es para demostrar el error.
//            SocioEntity socio2 = new SocioEntity("Juan Vidal","12345679",
//                    LocalDate.of(2001,Month.JUNE,24),targeta1);
//            em.persist(socio2);

//          Aqui se demuestra que podemos tener varias targetas sin socios pero no socios sin targeta
            TargetaSocioEntity targeta2 = new TargetaSocioEntity("CDBA-123-123-321");
            em.persist(targeta2);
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
