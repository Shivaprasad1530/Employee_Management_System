package HibernateLearning;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import org.hibernate.service.UnknownUnwrapTypeException;

import java.util.List;
import java.util.Scanner;

public class Launch {
    static Configuration cfg;
    static SessionFactory sf;
    static Session session;
    static Transaction tx;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        cfg = new Configuration();
        cfg.configure().addAnnotatedClass(Employee3.class).addAnnotatedClass(Department.class);
        sf = cfg.buildSessionFactory();
        session = sf.openSession();

        boolean exit = false;
        while (exit != true) {
            tx = session.beginTransaction();
            System.out.println("-- Employee Management System -- \n Select one of the operation from below ");
            System.out.println(" Add an Employee [1] \n Display all Employees[2] \n Find Employee by id[3] \n Update Employee Details[4] \n Delete an Employee[5] \n List Employees of a particular department[6] \n List Employees earning more than given amount[7]\n List all departments[8] \n Exit[9]");
            int n = scanner.nextInt();
            if (n == 1) {
                System.out.println("Enter details of Employee as follows: \n id, name, email, salary, dept_id");
                int id = scanner.nextInt();
                String name = scanner.next();
                String email = scanner.next();
                int salary = scanner.nextInt();
                Employee3 e1 = new Employee3(id, name, email, salary);
                int dept_id = scanner.nextInt();
                Department department = session.get(Department.class, dept_id);
                e1.setDepartment(department);
                session.persist(e1);
                System.out.println("Employee added successfully");
            } else if (n == 2) {
                Query query = session.createQuery("from Employee3 e");
                List<Employee3> e = query.getResultList();
                for(Employee3 i : e){
                    System.out.println(i);
                }
            } else if (n == 3) {
                System.out.println("Enter id");
                int id = scanner.nextInt();
                Employee3 e = session.get(Employee3.class,id);
                System.out.println(e);
            } else if (n == 4) {
                System.out.println("Enter id of the Employee to be updated");
                int id = scanner.nextInt();
                Employee3 e = session.get(Employee3.class,id);
                System.out.println(e);
                System.out.println("What you want to update \n name[1] \n email[2] \n salary[3]");
                int a = scanner.nextInt();
                if(a==1){
                    System.out.println("Enter name");
                    String name = scanner.next();
                    e.setName(name);
                } else if (a==2) {
                    System.out.println("Enter email");
                    String name = scanner.next();
                    e.setEmail(name);
                }else{
                    System.out.println("Enter salary");
                    int name = scanner.nextInt();
                    e.setSalary(name);
                }
                session.persist(e);
                System.out.println("Updated successfully");
                System.out.println(e);
            } else if (n == 5) {
                System.out.println("Enter id");
                int id = scanner.nextInt();
                Employee3 e = session.get(Employee3.class,id);
               session.remove(e);
                System.out.println("Employee deleted");
            } else if (n == 6) {
                System.out.println("Enter dept_id");
                int dep = scanner.nextInt();
                Department d = session.get(Department.class,dep );
                List<Employee3> employees = d.getEmployees();
                for (Employee3 e : employees){
                    System.out.println(e);
                }
            } else if (n == 7) {
                System.out.println("Enter salary");
                int salary = scanner.nextInt();
                Query query = session.createQuery("from Employee3 where salary > "+ salary);
                List<Employee3> e = query.getResultList();
                for(Employee3 emp : e){
                    System.out.println(emp);
                }
            } else if (n == 8) {
                Query query = session.createQuery("from Department e");
                List<Department> e = query.getResultList();
                for(Department i : e){
                    System.out.println(i);
                }
            } else if(n==9){
                exit = true;
            }else{
                System.out.println("Enter a valid key");
            }
            tx.commit();
            session.clear();
            System.out.println("-------------------------------------------------------------------------");
        }

    }
}
