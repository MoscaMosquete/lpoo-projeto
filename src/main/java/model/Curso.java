/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import javax.persistence.*;

/**
 *
 * @author vinif
 */
@Entity
public class Curso {
    @Id
    @Column(name = "curs_id")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;
    
    @Column(name = "curs_name", unique = true)
    private String name;
    
    @OneToMany(mappedBy = "curso")
    private List<Estudante> estudantes;
    
    @OneToMany(mappedBy = "curso")
    private List<Materia> materias;

    public Curso(){}
    
    public Curso(String name, List<Estudante> estudantes, List<Materia> materias) {
        this.name = name;
        this.estudantes = estudantes;
        this.materias = materias;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Estudante> getEstudantes() {
        return estudantes;
    }

    public void setEstudantes(List<Estudante> estudantes) {
        this.estudantes = estudantes;
    }

    public List<Materia> getMaterias() {
        return materias;
    }

    public void setMaterias(List<Materia> materias) {
        this.materias = materias;
    }
    
}
