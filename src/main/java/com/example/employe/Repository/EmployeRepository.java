package com.example.employe.Repository;
import com.example.employe.Entity.Employe;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeRepository
        extends JpaRepository<Employe, Long> {
}