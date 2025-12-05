/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;
import model.Curso;

/**
 *
 * @author vinif
 */
public class CursoDAO extends PersistenciaJPA {
    public List<Curso> listaCurso(){
    EntityManager em = getEntityManager();
        try {
            TypedQuery<Curso> query
                    = em.createQuery("SELECT v FROM Curso v", Curso.class);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public Curso buscaPorId(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Curso.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    public Curso buscarPorNome(String nome) {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT c FROM Curso c WHERE c.name = :nome";
            TypedQuery<Curso> query = em.createQuery(jpql, Curso.class);
            query.setParameter("nome", nome);
            
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null; 
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

