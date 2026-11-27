package org.example.hibernate;

import org.example.model.Alumno;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.List;

public class Hibernate {

    public static Configuration Configuracion() {
        Configuration configuration = new Configuration();
        configuration.setProperty(
                "hibernate.connection.driver_class","org.sqlite.JDBC"
        );
        configuration.setProperty(
                "hibernate.connection.url","jdbc:sqlite:orm.db"
        );
        configuration.setProperty(
                "hibernate.dialect","org.hibernate.community.dialect.SQLiteDialect"
        );
        configuration.setProperty(
                "hibernate.hbm2ddl.auto","update"
        );
        configuration.addAnnotatedClass(Alumno.class);
        return configuration;
    }
    public static SessionFactory crearFactory() {
        return Configuracion().buildSessionFactory();
    }

}
