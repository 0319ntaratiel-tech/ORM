package com.act1.daos;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.act1.entitys.Noticias;

import com.act1.utils.HibernateUtil;

public class NoticiaDao {

    public void guardarNoticia(Noticias noticia){
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession() ) {

            //comenzamos la transaccion
            transaction = session.beginTransaction();
            //guardamos el objeto usuario
            session.persist(noticia);
            //envio transaccion
            transaction.commit();
            
        } catch (Exception e) {
            if(transaction != null){
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }


    public List<Noticias> getNoticias(){

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Noticias", Noticias.class).list();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
