package com.act1.daos;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Date;
import java.util.List;

import com.act1.entitys.Permisos;
import com.act1.entitys.Usuario;
import com.act1.utils.HibernateUtil;

public class UsuarioDao {

    public void guardarUsuario(Usuario usuario, int idPermiso) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            try {
                Permisos p = session.find(Permisos.class, idPermiso);
                if (p == null)
                    throw new IllegalArgumentException("Permiso no encontrado: " + idPermiso);
                usuario.assignPermiso(p);
                session.persist(usuario);
                tx.commit();
            } catch (RuntimeException e) {
                if (tx.isActive())
                    tx.rollback();
                throw e;
            }
        }
    }

    
    public List<Usuario> getUsuarios() {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Usuario", Usuario.class).list();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Usuario> getUsuarioWithId(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Usuario U WHERE U.id = :id", Usuario.class).setParameter("id", id).list();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public void actualizarUsuario(int id, String nombre, String apellido, String DNI, Date fecha, boolean est_admi) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            try {
                Usuario u = session.find(Usuario.class, id);
                if (u == null)
                    throw new IllegalArgumentException("Usuario no encontrado: " + id);
                u.setNombre(nombre);
                u.setApellidos(apellido);
                u.setDNI(DNI);
                u.setFechaNacimiento(fecha);
                u.setEstudianteOadmi(est_admi);
                tx.commit();
            } catch (RuntimeException e) {
                if (tx.isActive())
                    tx.rollback();
                throw e;
            }
        }
    }

    public void eliminarUsuario(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            try {
                Usuario u = session.find(Usuario.class, id);
                if (u == null)
                    throw new IllegalArgumentException("Usuario no encontrado: " + id);

                tx.commit();
            } catch (RuntimeException e) {
                if (tx.isActive())
                    tx.rollback();
                throw e;
            }
        }
    }

}
