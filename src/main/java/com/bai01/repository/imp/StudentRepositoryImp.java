package com.bai01.repository.imp;

import com.bai01.model.Student;
import com.bai01.repository.StudentRepository;
import org.springframework.stereotype.Repository;


import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
public class StudentRepositoryImp implements StudentRepository {
    @PersistenceContext
    private EntityManager em;

    @Override
    public List<Student> getAllStudents() {
        return em.createQuery("from Student", Student.class).getResultList();
    }

    @Override
    public boolean addStudent(Student student) {
        try{
            em.persist(student);
            return true;
        } catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean updateStudent(Student student) {
        try{
            em.merge(student);
            return true;
        } catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteStudent(long id) {
        try{
            Student student = findStudentById(id);

            em.remove(student);
            return true;
        } catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Student findStudentById(long id) {
        return em.createQuery("from Student where id = :id", Student.class)
                .setParameter("id", id)
                .getSingleResult();
    }

    @Override
    public boolean checkStudentIsStudying(Student student) {
        try {
            Boolean rs = em.createQuery(
                            "select s.isStudying from Student s where s.id = :id", Boolean.class)
                    .setParameter("id", student.getId())
                    .getSingleResult();

            return rs != null && rs; // true nếu đang học
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
