package com.example.employe.Dto;
public class EmployeResponse {

    private Long id;
    private String name;
    private String desig;
    private String salary;

    public EmployeResponse() {
    }

    public EmployeResponse(Long id, String name, String desig, String salary) {
        this.id = id;
        this.name = name;
        this.desig = desig;
        this.salary=salary;
    }

   

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesig() {
        return desig;
    }

    public void setDesig(String desig) {
        this.desig = desig;
    }

    public String getSalary(){
        return salary;
    }

    public void setSalary(String salary){
        this.salary=salary;
    }
}
