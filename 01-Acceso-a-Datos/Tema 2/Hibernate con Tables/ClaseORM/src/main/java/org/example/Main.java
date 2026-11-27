package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.stat.Statistics;

import java.util.List;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        Configuration configuracion = new Configuration();
        configuracion.setProperty("hibernate.connection.driver_class", "org.sqlite.JDBC");
        configuracion.setProperty("hibernate.connection.url", "jdbc:sqlite:orm.db");
        configuracion.setProperty("hibernate.dialect",
                "org.hibernate.community.dialect.SQLiteDialect");
        configuracion.setProperty("hibernate.hbm2ddl.auto", "update");
        configuracion.setProperty("hibernate.show_sql", "true");
        configuracion.setProperty("hibernate.format_sql", "true");

        configuracion.addAnnotatedClass(Alumno.class);

        configuracion.setProperty("hibernate.generate_statistics", "true");
        configuracion.addAnnotatedClass(Tutor.class);

        try (SessionFactory factory = configuracion.buildSessionFactory()){
            prepararDatos(factory);
            listar(factory);
            demo_N1(factory, true);
        }
    }
    public static void prepararDatos(SessionFactory factory){
        try(Session session = factory.openSession()){
            Transaction tx = session.beginTransaction();
            try{
                session.createMutationQuery("DELETE FROM Alumno").executeUpdate();
                session.createMutationQuery("DELETE FROM Tutor").executeUpdate();

                UUID id1 = UUID.randomUUID();
                UUID id2 = UUID.randomUUID();
                UUID id3 = UUID.randomUUID();
                UUID id4 = UUID.randomUUID();

                session.persist(new Tutor(id1,"Carlos","Garcia"));
                session.persist(new Tutor(id2,"Pablo","Ruiz"));
                session.persist(new Tutor(id3,"Laura","Sánchez"));
                session.persist(new Tutor(id4,"Andrés","Navarro"));

                Alumno juan = new Alumno(UUID.randomUUID(),"Juan","Acceso a Datos", 7.5);
                Alumno ana = new Alumno(UUID.randomUUID(),"Ana","Acceso a Datos", 4.2);
                Alumno luis = new Alumno(UUID.randomUUID(),"Luis","Programación", 6);
                Alumno marta = new Alumno(UUID.randomUUID(),"Marta","Acceso a Datos", 9.8);

                juan.setTutor(session.find(Tutor.class,id1));
                ana.setTutor(session.find(Tutor.class,id2));
                luis.setTutor(session.find(Tutor.class,id3));
                marta.setTutor(session.find(Tutor.class,id4));

                session.persist(juan);
                session.persist(ana);
                session.persist(luis);
                session.persist(marta);

                tx.commit();
                System.out.println("Datos de prueba cargados");
            }catch (RuntimeException e){
                System.out.println("[ERROR] Al cargar los datos");
                if (tx.isActive()) tx.rollback();
                throw e;
            }
        }
    }
    public static void listar(SessionFactory factory){
        try (Session session = factory.openSession()){
            List<Alumno> alumnos = session.createQuery(
                    "FROM Alumno ORDER BY id", Alumno.class
            ).getResultList();
            if (alumnos.isEmpty()){
                System.out.println("No hay alumnos en la lista");
                return;
            }
            for (Alumno alumno: alumnos){
                System.out.println(alumno);
            }
        }
    }

    static void demo_N1(SessionFactory factory, boolean conFetch) {
        System.out.println("\n===== DEMO N+1: " + (conFetch ? "CON" : "SIN") + " JOIN FETCH =====");

        Statistics stats = factory.getStatistics();
        stats.clear();

        try (Session sesion = factory.openSession()) {
            String jpql = conFetch
                    ? "SELECT a FROM Alumno a JOIN FETCH a.tutor ORDER BY a.id"
                    : "SELECT a FROM Alumno a ORDER BY a.id";
            System.out.println("Consulta: " + jpql);

            List<Alumno> alumnos = sesion.createQuery(jpql, Alumno.class).getResultList();

            for (Alumno alumno : alumnos) {
                System.out.println(alumno.getNombre() + " -> " + alumno.getTutor().getNombre());
            }
        }
        System.out.println("Sentencias SQL ejecutadas: " + stats.getPrepareStatementCount());
    }
}