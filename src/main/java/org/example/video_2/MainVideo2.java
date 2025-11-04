package org.example.video_2;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.video_1.model.Empleado;

import java.time.LocalDate;
import java.time.Month;
import java.util.HashMap;
import java.util.Map;

public class MainVideo2 {
    public static void main(String[] args) {
        Map<String,String> properties = new HashMap<>();
        properties.put("hibernate.show_sql","true");
        EntityManager em = null;
        EntityManagerFactory emf = null;
        try{
//            Crea EntityManagerFactory
            emf = Persistence.createEntityManagerFactory(
                    "lab-persistence-unit",
                    properties);
//            Crea el EntityManager
            em = emf.createEntityManager();
//          Mostrar Propiedades Debug
            System.out.println("==== Propiedades de la conexion ====");
            Map<String,Object> propiedadesPool = emf.getProperties();
            for(Map.Entry<String, Object> entry: propiedadesPool.entrySet()){
                System.out.println(String.format("%s = %s",entry.getKey(),entry.getValue()));
            }
//            Realiza las operaciones de transaccion
            System.out.println("\n==== Iniciando la transaccion ====");
//            Iniciando transaccion
            em.getTransaction().begin();

//            Aqui utilizamos el metodo persist
//            Empleado empleado1 = new Empleado(1,
//                    "Juan Cardillo",
//                    LocalDate.of(1998, Month.JUNE,17),
//                    1458.3);
//            em.persist(empleado1);
//            System.out.println("Empleado 1 : "+empleado1.toString());

//             Metodo Find
//            Empleado empleado2 = em.find(Empleado.class,1);
//            Empleado empleado3 = em.find(Empleado.class,1);
//            System.out.println("Empleado 2: "+empleado2.toString());
//            System.out.println("Empleado 3: "+empleado3.toString());
//            if(empleado2 == empleado3){
//                System.out.println("Los objetos son iguales");
//            }

//            Metodo Refresh
//            Empleado empleado2 = em.find(Empleado.class,1);
//            System.out.println("Empleado 2: "+empleado2.toString());
//            empleado2.setNombre("Luis Garcia");
//            System.out.println("Emleado 2: "+empleado2.toString());
//            em.refresh(empleado2);
//            System.out.println("Empleado 2: "+empleado2.toString());

//            Metodo getReferencer(Este metodo solo se ejecuta si es necesario)
//            Si la linea 66 se executa sola, no hace la busqueda ya que nada
//            lo necesita.Pero si se ejecutan la linea 66 y la linea 67   juntas  si hace la consulta
//            a la base de datos
//            Empleado empleado4 = em.getReference(Empleado.class,1);
//            System.out.println("Empleado 4: "+empleado4.toString());

//            Modificacion
//            empleado4.setNombre("Luis Garcia");
//
////            Remove
//            em.remove(empleado4);
//            System.out.println(empleado4.toString());

//              Detach
//            Elimina del contexto de persistencia
//            Empleado empleado5 = em.find(Empleado.class,1);
//            em.detach(empleado5);
//            em.remove(empleado5);

//            Merge
//            Empleado empleado6 =new Empleado (1,
//                                "Alexis Pena",
//                                LocalDate.of(1995,Month.JANUARY,7),
//                                1198.9
//            );
//            em.merge(empleado6);
//            Empleado empleado7 =new Empleado (2,
//                    "Oscar Alvares",
//                    LocalDate.of(1992,Month.FEBRUARY,22),
//                    1798.9
//            );
//            em.merge(empleado7);

//            flush
//            Empleado empleado8 = new Empleado(3,
//                    "Alberto Gonzales",
//                    LocalDate.of(1990,Month.MAY,25),
//                    1233.7
//            );
//            em.persist(empleado8);
//            em.flush();
//            System.out.println("Empleado 8"+empleado8.toString());
//
//            em.getTransaction().commit();
//
//            System.out.println("Fin de la transaccion");

//            Clear y Contains
            Empleado empleado9 = em.find(Empleado.class,1);
            if(em.contains(empleado9)){
                System.out.println("El empleado 9 esta en el contexto de persistencia");
            }else{
                System.out.println("El empleado 9 no esta en el contexto de persistencia");
            }
            em.clear();
            if(em.contains(empleado9)){
                System.out.println("El empleado 9 esta en el contexto de persistencia");
            }else{
                System.out.println("El empleado 9 no esta en el contexto de persistencia");
            }
        }catch(Exception e){
            if(em != null && em.getTransaction().isActive()){
                em.getTransaction().rollback();
                System.out.println("=== Transaccion Revertida por error ===");
            }
            e.printStackTrace();
        }finally {
//            Cerrar los recursos correctamente
            if(em!=null && em.isOpen()){
                em.close();
            }
            if(emf!=null && emf.isOpen()){
                emf.close();
            }
        }
    }
}
