/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import model.Estudante;

/**
 *
 * @author vinif
 */
public class EstudanteDAO extends PersistenciaJPA {
    
    public List<Estudante> listaEstudante() {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Estudante> query
                    = em.createQuery("SELECT e FROM Estudante e", Estudante.class);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public Estudante buscaPorId(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Estudante.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public List<Estudante> buscarPorNome(String nome) {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT e FROM Estudante e WHERE LOWER(e.nome) LIKE LOWER(:nome)";
            
            TypedQuery<Estudante> query = em.createQuery(jpql, Estudante.class);
            
            query.setParameter("nome", "%" + nome + "%");
            
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Estudante buscarPorMatricula(String matricula) {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT e FROM Estudante e WHERE e.matricula = :matricula";
            TypedQuery<Estudante> query = em.createQuery(jpql, Estudante.class);
            query.setParameter("matricula", matricula);
            return query.getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }
}