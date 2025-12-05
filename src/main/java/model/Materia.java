/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.persistence.*;

/**
 *
 * @author vinif
 */
@Entity
public class Materia {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "mate_id")
    private int id;
    
    @Column(name = "mate_nome", unique = true)
    private String nome;
    
    @Column(name = "mate_desc")
    private String desc;
    
    @ManyToMany(mappedBy = "materias")
    private List<Estudante> estudantes;
    
    @ManyToOne
    @JoinColumn(name = "materia_professor")
    private Professor professor;
    
    @ManyToOne
    @JoinColumn(name = "materia_curso")
    private Curso curso;

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }
    
    public Materia(){}

    public Materia(String nome, String desc, List<Estudante> estudantes, Professor professor, Curso curso) {
        this.nome = nome;
        this.desc = desc;
        this.estudantes = estudantes;
        this.professor = professor;
        this.curso = curso;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public List<Estudante> getEstudantes() {
        return estudantes;
    }

    public void setEstudantes(List<Estudante> estudantes) {
        this.estudantes = estudantes;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }
    
    
    
}
