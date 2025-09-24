package org.example;

import jakarta.persistence.criteria.Root;
import org.example.entities.Student;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import org.hibernate.query.Query;
import org.hibernate.query.criteria.HibernateCriteriaBuilder;
import org.hibernate.query.criteria.JpaCriteriaQuery;


import java.util.List;

public class StudentService {

        private SessionFactory sessionFactory= HibernateUtil.getSessionFactory();




    public void saveStudent(Student stu){
        try(Session session=sessionFactory.openSession()){

            Transaction beginTransaction=session.beginTransaction();
            session.persist(stu);
            beginTransaction.commit();

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public Student getById(long id){
        try(Session session=sessionFactory.openSession()){
            Student stu=session.find(Student.class,id);
            return stu;

        }catch(Exception e){
            e.printStackTrace();
        }
        return null;
    }

    //update -----

    public Student updateStudent(long id,Student stu){
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();

            Student oldStudent = session.find(Student.class, id);
            if (oldStudent != null) {

                oldStudent.setCourse(stu.getCourse());
                oldStudent.setName(stu.getName());

                Student updatedStudent = session.merge(oldStudent);
                transaction.commit();
                return updatedStudent;
            }
            transaction.commit();
            return null;
        }
    }


    //Delete------------
        public void deleteStudent(long id){
            try(Session session=sessionFactory.openSession()){
               Transaction transaction=session.beginTransaction();
               Student oldStudent=session.find(Student.class,id);
               if(oldStudent!=null){
                    session.remove(oldStudent);


               }else{
                   System.out.println("--------------------Please Enter Valid ID:-----------------------");
               }
               transaction.commit();

            }catch (Exception e){
                System.out.println("------------------SuccessFully Delete Data----------------------");
                   e.printStackTrace();
            }
    }

    //get all Student
    public List<Student> getAllStudent(){
        List<Student>query1=null;
        try(Session session=sessionFactory.openSession()) {
            String getHQL = "FROM Student";
            Query<Student> query = session.createQuery(getHQL,Student.class);
            query1= query.list();

        }catch (Exception e){
            e.printStackTrace();
        }
        return query1;

    }

    //Get Student by Name

    public Student getStudentByName(String name1){
        try(Session session=sessionFactory.openSession()){
            String getByNameHQL="FROM Student WHERE name= :name";
            Query<Student> query=session.createQuery(getByNameHQL,Student.class);
            query.setParameter("name",name1);
            return query.uniqueResult();


        }
    }
    public List<Student> getStudentCourse(String course1){
        try(Session session=sessionFactory.openSession()) {
            HibernateCriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
            JpaCriteriaQuery<Student> query=criteriaBuilder.createQuery(Student.class);
            Root<Student> root=query.from(Student.class);
            query.select(root).where(criteriaBuilder.equal(root.get("course"), course1));
            Query query1=session.createQuery(query);
            return query1.getResultList();

        }
    }


}
