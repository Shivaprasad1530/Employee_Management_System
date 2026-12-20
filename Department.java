package HibernateLearning;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "Department")
public class Department {
    @Id
    @Column(name = "id")
    private int id;
    @Column(name = "name")
    private String name;
    @Column(name = "manager_Name")
    private String manager_Name;
    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)
    List<Employee3> employees;

    public Department(){}

    public Department(int id, String name, String manager_Name) {
        this.id = id;
        this.name = name;
        this.manager_Name = manager_Name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getManager_Name() {
        return manager_Name;
    }

    public void setManager_Name(String manager_Name) {
        this.manager_Name = manager_Name;
    }

    public List<Employee3> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee3> employees) {
        this.employees = employees;
    }

    @Override
    public String toString() {
        return "Department{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", manager_Name='" + manager_Name + '\'' +
                '}';
    }
}
