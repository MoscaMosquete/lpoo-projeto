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
public class Estudante extends Pessoa implements Serializable{

    @Id
    @Column(name = "estu_id")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "curso_estudante", nullable=false)
    private Curso curso;
    
    @ManyToMany()
    @JoinTable(
            name = "materias_estudante", 
            joinColumns = @JoinColumn(name = "estu_id"), 
            inverseJoinColumns = @JoinColumn(name = "mate_id") 
    )
    private List<Materia> materias;
    
    @ManyToMany()
    @JoinTable(
            name = "materias_completas", 
            joinColumns = @JoinColumn(name = "estu_id"), 
            inverseJoinColumns = @JoinColumn(name = "mate_id") 
    )
    private List<Materia> materiasCompletas;
    
    public Estudante(){}

    public Estudante(Curso curso, Materia materias) {
        this.curso = curso;
        this.materias = new ArrayList<Materia>();
    }

    public Long getId() {
        return id;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public List<Materia> getMaterias() {
        return materias;
    }

    public void setMaterias(List<Materia> materias) {
        this.materias = materias;
    }
    
    public void addMateria(Materia materia){
        this.materias.add(materia);
    }
    
    public void removeMateria(int i){
        this.materias.remove(i);
    }

    public List<Materia> getMateriasCompletas() {
        return materiasCompletas;
    }

    public void setMateriasCompletas(List<Materia> materiasCompletas) {
        this.materiasCompletas = materiasCompletas;
    }

}
