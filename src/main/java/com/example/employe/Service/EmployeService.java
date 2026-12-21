package com.example.employe.Service;

import org.springframework.stereotype.Service;

import com.example.employe.Entity.Employe;
import com.example.employe.Repository.EmployeRepository;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeService {
    
    private final EmployeRepository repository;

    public EmployeService(EmployeRepository repository){
         this.repository=repository;
    }

    //post 
    public Employe addEmploye(Employe employe){
        employe.setId(null);
        return repository.save(employe);
    }

    //Get all
    public  List<Employe> getAllEmployes(){
        return repository.findAll();
    }

    // get by id
    public Optional<Employe> getById(Long id) {
    return repository.findById(id);

}
    
    // put update   
    public Optional<Employe>updateEmploye(Long id,Employe upEmploye){
        return repository.findById(id).map(existingEmploye ->{
        existingEmploye.setName(upEmploye.getName());
        existingEmploye.setDesig(upEmploye.getDesig());
        existingEmploye.setSalary(upEmploye.getSalary());
        return repository.save(existingEmploye);        
        });
    }

    //delete  by id 
    public void deleteEmploye(Long id){
        if(!repository.existsById(id)){
            throw new RuntimeException("Student not found"+id);
        }
        repository.deleteById(id);
    
    } 
    
    
}
