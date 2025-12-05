/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import javax.persistence.*;

/**
 *
 * @author vinif
 */
@Entity
public class Professor extends Pessoa implements Serializable{
    
    @Id
    @Column(name = "prof_id")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int id;

    public Professor() {
    }

    public int getId() {
        return id;
    }
    
}
