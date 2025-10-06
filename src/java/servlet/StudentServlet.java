package servlet;

import db.StudentTable;
import java.io.IOException;
import java.util.List;
import javax.ejb.EJB;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Student;

@WebServlet(name = "StudentServlet", urlPatterns = {"/Student"})
public class StudentServlet extends HttpServlet {
    
    @EJB 
    private StudentTable studentTable;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<Student> studentList = studentTable.findAllStudent(); 
        request.setAttribute("students", studentList);
        
        request.getRequestDispatcher("/form.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        
        try {
           
            Integer id = Integer.valueOf(request.getParameter("studentId"));
            String name = request.getParameter("studentName");
            double gpa = Double.parseDouble(request.getParameter("studentGpa"));
            
            
            Student existing = studentTable.findStudentById(id); 

            if (existing != null) {
                request.setAttribute("errorMessage", "There is an existing student with this ID ");
                
                List<Student> all = studentTable.findAllStudent(); 
                request.setAttribute("students", all);
                
                request.getRequestDispatcher("/error.jsp").forward(request, response);
            } else {
                
                Student stu = new Student(id, name, gpa);
                
                studentTable.insertStudent(stu); 
                request.setAttribute("successMessage", "Student added ");

                
                List<Student> all = studentTable.findAllStudent(); 
                request.setAttribute("students", all);
                
                request.getRequestDispatcher("/result.jsp").forward(request, response);
            }
        }
        catch (Exception e) {
            request.setAttribute("errorMessage", "error kraf baby: " + e.getMessage());
            
            
            List<Student> all = studentTable.findAllStudent(); 
            request.setAttribute("students", all);
            
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }
}