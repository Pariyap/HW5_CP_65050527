package db;

import model.Student;
import java.util.List;
import javax.ejb.Stateless; // Keep this annotation for CMT
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

@Stateless 
public class StudentTable {

    @PersistenceContext(unitName = "StudentEnrollPU")
    private EntityManager em;

   
    public void insertStudent(Student stu) {
        em.persist(stu);
    }
    
   
    public void updateStudent(Student stu) {
        
        Student fromDb = em.find(Student.class, stu.getStudentId());
        if (fromDb != null) {
            fromDb.setStudentName(stu.getStudentName());
            fromDb.setGpa(stu.getGpa());
            em.merge(fromDb); 
        }
    }
    
    
    public Student findStudentById(Integer id) {
        
        return em.find(Student.class, id);
    }
    
    
    public List<Student> findAllStudent() {
       
        return em.createNamedQuery("Student.findAll", Student.class).getResultList();
    }
    

    public List<Student> findEmployeeByName(String name) {
        Query query = em.createNamedQuery("Student.findByStudentName");
        query.setParameter("name", name);
        return query.getResultList();
    }
    
   
    public void removeStudent(Student stu) {
        
        Student fromDb = em.find(Student.class, stu.getStudentId());
        if (fromDb != null) {
            em.remove(fromDb);
        }
    }
}