package com.act1.utils;

import java.util.Properties;

import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;
import org.hibernate.service.ServiceRegistry;

import com.act1.entitys.Categorias;
import com.act1.entitys.Noticias;
import com.act1.entitys.Permisos;
import com.act1.entitys.Roles;
import com.act1.entitys.Usuario;

public class HibernateUtil {
    //Factoria de sesion
    private static SessionFactory sessionFactory;
    public static SessionFactory getSessionFactory(){
        try {
            Configuration con = new Configuration();

            //configuracion de hibernate
            Properties settings = new Properties();
            settings.put(Environment.DRIVER, "com.mysql.cj.jdbc.Driver");
            settings.put(Environment.URL, "jdbc:mysql://localhost:3306/actividad2_1_db");
            settings.put(Environment.USER, "root");
            settings.put(Environment.PASS, "root");
            settings.put(Environment.SHOW_SQL, "true");
            settings.put(Environment.FORMAT_SQL, "true");
            settings.put(Environment.HBM2DDL_AUTO, "create-drop");

            con.setProperties(settings);
            con.addAnnotatedClass(Usuario.class);
            con.addAnnotatedClass(Categorias.class);
            con.addAnnotatedClass(Noticias.class);
            con.addAnnotatedClass(Permisos.class);
            con.addAnnotatedClass(Roles.class);

            ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder().applySettings(settings).build();

            sessionFactory = con.buildSessionFactory(serviceRegistry);




        } catch (Exception e) {
            e.printStackTrace();
        }
        return sessionFactory;
    }

}