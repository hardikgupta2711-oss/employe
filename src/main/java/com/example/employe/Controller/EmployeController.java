package com.example.employe.Controller;
//import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.employe.Entity.Employe;

import org.springframework.http.ResponseEntity;

import com.example.employe.Service.EmployeNotFoundException;
//import com.example.dataBase.Repository.StudentRepository;
import com.example.employe.Service.EmployeService;

import jakarta.validation.Valid;

//import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;


@RestController 
@RequestMapping("/employes")
public class EmployeController {
    private final EmployeService service;
    
    public EmployeController(EmployeService service){
        this.service=service;
    }


@PostMapping("/employes")
public ResponseEntity<Employe> addEmploye( @Valid @RequestBody Employe employe){
    Employe s=service.addEmploye(employe);
    return ResponseEntity.status(201).body(s);
}



//real all
@GetMapping
public List<Employe>getEmploye(){
    return service.getAllEmployes();
}

@GetMapping("/{id}")
public ResponseEntity<Employe> getEmployeById(@PathVariable Long id){
    
    
    return service.getById(id).map(ResponseEntity::ok).orElseThrow(()->new EmployeNotFoundException("Employee Not Found "+id));
    

}

@PutMapping("/{id}")
public ResponseEntity<Employe>updateEmploye(@PathVariable long id,@RequestBody Employe employe){
    return service.updateEmploye(id, employe).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
}

//delete by  id 
@DeleteMapping ("/{id}")
public ResponseEntity<String>employeDel(@PathVariable Long id ){
    service.deleteEmploye(id);
    return 
    ResponseEntity.ok("student with id "+id+ "deleted succesfully");
}
}
