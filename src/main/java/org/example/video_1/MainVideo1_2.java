package org.example.video_1;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.video_1.config.PersistenceUnitInfoImpl;
import org.hibernate.jpa.HibernatePersistenceProvider;

import javax.sound.midi.Soundbank;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class MainVideo1_2 {
    public static void main(String[] args) {
        Map<String,String> properties = new HashMap<>();
        properties.put("hibernate.show_sql","true");
        EntityManager em = null;
        EntityManagerFactory emf = null;

        try{
//            Crea EntitiManagerFactory
            emf = Persistence.createEntityManagerFactory(
                    "lab-persistence-unit",
                    properties);

//            Crea EntityManager
            em = emf.createEntityManager();

//            Mostrar Propiedades Debug
            System.out.println("==== Propiedadesde la conexion ====");
            Map<String, Object> propiedadesPool = emf.getProperties();
            for(Map.Entry<String,Object> entry : propiedadesPool.entrySet()){
                System.out.println(String.format("%s = %s",entry.getKey(), entry.getValue()));
            }
//            Realizar las operaciones de transaccion
            System.out.println("\n=== Iniciando de la transaccion ===");
            em.getTransaction().begin();

//            Aqui puedes hacer operaciones  JPA(persist,find,etc)
            em.getTransaction().commit();
            System.out.println(" === Transaccion completada ===");
        }catch(Exception e){
            if(em!=null && em.getTransaction().isActive()){
                em.getTransaction().rollback();
                System.out.println("=== Transaccion revertida por error ===");
            }
            e.printStackTrace();
        }finally {
//            Cerrar nuestros recursos correctamente
            if(em!=null && em.isOpen()){
                em.close();
            }
            if(emf!=null && emf.isOpen()){
                emf.close();
            }
        }
    }

}
