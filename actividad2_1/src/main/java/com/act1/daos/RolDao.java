package com.act1.daos;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.act1.entitys.Roles;
import com.act1.utils.HibernateUtil;

public class RolDao {

    public void guardarRol(Roles rol){
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession() ) {

            //comenzamos la transaccion
            transaction = session.beginTransaction();
            //guardamos el objeto usuario
            session.persist(rol);
            //envio transaccion
            transaction.commit();
            
        } catch (Exception e) {
            if(transaction != null){
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }
}
