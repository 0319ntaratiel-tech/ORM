package com.orm.utils;

import java.util.Properties;

import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;
import org.hibernate.service.ServiceRegistry;

import com.orm.entity.Student;

public class HibernateUtil {

    //Factoria de sesion
    private static SessionFactory sessionFactory;
    public static SessionFactory getSessionFactory(){
        try {
            Configuration con = new Configuration();

            //configuracion de hibernate
            Properties settings = new Properties();
            settings.put(Environment.DRIVER, "com.mysql.cj.jdbc.Driver");
            settings.put(Environment.URL, "jdbc:mysql://localhost:3306/hibernate_db?useSSL=false");
            settings.put(Environment.USER, "root");
            settings.put(Environment.PASS, "root");
            settings.put(Environment.SHOW_SQL, "true");
            settings.put(Environment.HBM2DDL_AUTO, "create-drop");

            con.setProperties(settings);
            con.addAnnotatedClass(Student.class);

            ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder().applySettings(settings).build();

            sessionFactory = con.buildSessionFactory(serviceRegistry);




        } catch (Exception e) {
            e.printStackTrace();
        }
        return sessionFactory;
    }

}
