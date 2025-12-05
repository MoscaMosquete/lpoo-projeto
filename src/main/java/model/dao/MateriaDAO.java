/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;
import model.Materia;

/**
 *
 * @author vinif
 */
public class MateriaDAO extends PersistenciaJPA {
    
    public List<Materia> listaMateria() {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Materia> query
                    = em.createQuery("SELECT m FROM Materia m", Materia.class);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Materia buscaPorId(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Materia.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public Materia buscarPorNome(String nome) {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT c FROM Materia c WHERE c.nome = :nome";
            TypedQuery<Materia> query = em.createQuery(jpql, Materia.class);
            query.setParameter("nome", nome);
            
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null; 
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public List<Materia> buscarPorCurso(Long cursoId) {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT m FROM Materia m WHERE m.curso.id = :cursoId";
            TypedQuery<Materia> query = em.createQuery(jpql, Materia.class);
            query.setParameter("cursoId", cursoId);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}