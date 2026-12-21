package com.example.employe.Entity;
import java.util.Optional;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
//import jakarta.validation.constraint.*;
import jakarta.validation.constraints.Pattern;



@Entity
public class Employe {

    
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //private String name;
    //private String desig;
    //private String salary;

    //setting validation 
    @NotBlank(message="employe name is required")
    @Size(max=50,message="size shoild not be exceed 50 characters0")
    private String name;

    @NotBlank(message="employe designation is required")
    @Size(max=100,message="employe desig shopuld not be exceed 100 characters")
    private String desig;

    @NotBlank(message="employe salary should be required")
    @Pattern(regexp = "^[0-9]{1,10}$",message="salary should not more then 10numerics")
    private String salary;

    //id
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    //Name
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name= name;
    }

    //Desig
    public String getDesig(){
        return desig;
    }
    public void setDesig(String desig){
        this.desig= desig;
    }

    //salary
    public String getSalary(){
        return salary;
    }
    public void setSalary(String salary){
        this.salary=salary;
    }
    public Optional<Employe> map(Object object) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'map'");
    }
    public Employe orElseThrow(Object object) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'orElseThrow'");
    }
}
