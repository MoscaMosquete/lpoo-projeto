/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import model.Professor;

/**
 *
 * @author vinif
 */
public class ProfessorDAO extends PersistenciaJPA {
    
    public List<Professor> listaProfessor() {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Professor> query
                    = em.createQuery("SELECT p FROM Professor p", Professor.class);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Professor buscaPorId(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Professor.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public List<Professor> buscarPorNome(String nome) {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT e FROM Professor e WHERE LOWER(e.nome) LIKE LOWER(:nome)";
            
            TypedQuery<Professor> query = em.createQuery(jpql, Professor.class);
            
            query.setParameter("nome", "%" + nome + "%");
            
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Professor buscarPorMatricula(String matricula) {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT e FROM Professor e WHERE e.matricula = :matricula";
            TypedQuery<Professor> query = em.createQuery(jpql, Professor.class);
            query.setParameter("matricula", matricula);
            return query.getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }
}