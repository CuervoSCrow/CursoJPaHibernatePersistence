package org.example.video_1;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.example.video_1.config.PersistenceUnitInfoImpl;
import org.hibernate.jpa.HibernatePersistenceProvider;

import java.util.HashMap;
import java.util.Map;

public class MainVideo1 {
    public static void main(String[] args) {
        Map<String, String> properties = new HashMap<>();
        EntityManager em = null;
        EntityManagerFactory emf = null;
        try{
//            Crea la EntityManagerFactory
            emf =
            new HibernatePersistenceProvider()
                    .createContainerEntityManagerFactory(
                            new PersistenceUnitInfoImpl(),
                            properties);
//            Crea el EntityManager despues de tener emf
            em = emf.createEntityManager();

            Map<String, Object> propiedadesPool= em.getProperties();
            for(Map.Entry<String,Object> entry : propiedadesPool.entrySet()){
                System.out.println(String.format("%s = %s",entry.getKey(),entry.getValue()));
            }

//          Realiza las operaciones de transaccion
            em.getTransaction().begin();
            System.out.println("Inicio de la transaccion");
//            Aqui puedes hacer operaciones JPA(persist,find,etc)
            em.getTransaction().commit();
            System.out.println("Fin de la Transaccion");
        }catch (Exception e){
            if(em!=null && em.getTransaction().isActive()){
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        }finally {
//            Cerrar nuestro recurso correctamente
            if(em!=null && em.isOpen()){
                em.close();
            }
            if(emf!=null && emf.isOpen()){
                emf.close();
            }
        }
    }

    public static class MainVideo1_2 {
    }
}
