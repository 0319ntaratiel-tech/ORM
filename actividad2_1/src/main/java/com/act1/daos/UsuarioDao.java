package com.act1.daos;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

import com.act1.entitys.Usuario;
import com.act1.utils.HibernateUtil;

public class UsuarioDao {

    public void guardarUsuario(Usuario usuario){
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession() ) {

            //comenzamos la transaccion
            transaction = session.beginTransaction();
            //guardamos el objeto usuario
            session.persist(usuario);
            //envio transaccion
            transaction.commit();
            
        } catch (Exception e) {
            if(transaction != null){
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public List<Usuario> getUsuarios(){

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Usuario", Usuario.class).list();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Usuario> getUsuarioWithId(int id){
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Usuario U WHERE U.id = :id", Usuario.class).setParameter("id", id).list();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
