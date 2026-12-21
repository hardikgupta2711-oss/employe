package com.example.employe.Dto;
//import com.example.employe.Controller.*;
import com.example.employe.Entity.Employe;

public class EmployeMapper {

    public static Employe toEntity(EmployeRequest request) {
        Employe employe = new Employe();

        employe.setName(request.getName());
        employe.setDesig(request.getDesig());
        employe.setSalary(request.getSalary());


        return employe;
    }

    public static EmployeResponse toResponse(Employe employe) {
        return new EmployeResponse(
                employe.getId(),
                employe.getName(),
                employe.getDesig(),
                employe.getSalary()
        );
    }
}
