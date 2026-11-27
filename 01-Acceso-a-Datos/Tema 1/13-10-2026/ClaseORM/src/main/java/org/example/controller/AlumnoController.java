package org.example.controller;

import org.example.model.Alumno;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.List;

import static org.example.hibernate.Hibernate.crearFactory;


public class AlumnoController {
    private static final SessionFactory FACTORY = crearFactory();
    public void crearAlumno(Alumno alumno) {
        try (Session session = FACTORY.openSession()) {
            Transaction transaction = session.beginTransaction();
            try {
                session.persist(alumno);
                transaction.commit();
                System.out.println("Transaccion correcta. Id generado: " + alumno.getId());
            } catch (Exception e) {
                transaction.rollback();
                System.out.println("ERROR al procesar el alumno: " + e.getMessage());
            }
        }
    }
    public List<Alumno> crearAlumnos(List<Alumno> alumnos){
        List<Alumno> listaAlumnos = new ArrayList<>();
        try(Session session = FACTORY.openSession()) {
            Transaction transaction = session.beginTransaction();
            try {
                for (Alumno alumno : alumnos) {
                    session.persist(alumno);
                    listaAlumnos.add(alumno);
                }
                transaction.commit();
                System.out.println("Transaccion masiva correcta");

            } catch (Exception e) {
                transaction.rollback();
                System.out.println("ERROR al procesar el alumno: " + e.getMessage());
            }
        }
        return listaAlumnos;
    }
    public List<Alumno> buscarPorNombre (String nombre){
        List<Alumno> encontrados = new ArrayList<>();
        try(Session session = FACTORY.openSession()){
            encontrados = session.createQuery("FROM Alumno WHERE nombre = :nombreBuscado", Alumno.class)
                    .setParameter("nombreBuscado",nombre)
                    .getResultList();
        }catch (Exception e ){
            System.out.println("ERROR al encontrar al alumno: " + e.getMessage());
        }
    return encontrados;
    }
    public void eliminarAlumnoPorId(int id){
        try(Session session = FACTORY.openSession()){
            Transaction transaction = session.beginTransaction();
            try{
                Alumno alumno = session.find(Alumno.class, id);

                if (alumno != null){
                    session.remove(alumno);
                    transaction.commit();
                    System.out.println("Alumno eliminado correctamente");
                }else {
                    System.out.println("No se encontro un alumno con el id: "+id);
                }
            }catch (Exception e ){
                transaction.rollback();
                System.out.println("ERROR al eliminar el alumno: "+e.getMessage());
            }
        }
    }
}
