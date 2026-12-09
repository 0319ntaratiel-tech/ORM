package com.orm.dao;


import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.orm.entity.Student;
import com.orm.utils.HibernateUtil;

public class StudentDao {

    public void saveStudent(Student student){
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession() ) {

            //comenzamos la transaccion
            transaction = session.beginTransaction();
            //guardamos el objeto estudiante
            session.persist(student);
            //envio transaccion
            transaction.commit();
            
        } catch (Exception e) {
            if(transaction != null){
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }


    public List<Student> getStudents(){

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Student", Student.class).list();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Student> getStudentWithId(int id){
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Student S WHERE S.id = :id", Student.class).setParameter("id", id).list();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
